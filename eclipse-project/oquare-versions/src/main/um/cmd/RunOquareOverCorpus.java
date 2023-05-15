package um.cmd;

import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.semanticweb.owlapi.io.SystemOutDocumentTarget;

import um.gwt.shared.oquare.ws.CorpusInfo;
import um.gwt.shared.oquare.ws.VersionInfo;
import um.library.cmdio.CmdInputOutput;
import um.library.r.RMetricFramesCreator;
import um.library.r.RPipeline;
import um.library.r.connector.RUtils;
import um.library.r.RPipelineStabilityIndex;
import um.library.regex.MyRegexParsers;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.oquare.versions.tools.IOManager;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;

public class RunOquareOverCorpus {

	public static void main(String[] args) throws Exception {

		// Compose all the parameters as a single line...
		String inputParameters = CmdInputOutput.toString(args);

		// Show the help...
		if ((args.length == 0) || (inputParameters.contains("--help"))) {
			System.out.println(getDescriptionOfParameters());
			System.exit(0);
		}

		// Extract the parameters according to the format...
		String targetCorpusFilePath = MyRegexParsers.extractInputParameter("targetCorpusFilePath", inputParameters);
		String outDirPath = MyRegexParsers.extractInputParameter("outDirPath", inputParameters);

		try {

			// Load the corpus
			CorpusInfo corpusInfo = (CorpusInfo) LoadFromXML.file2obj(CorpusInfo.class, new File(targetCorpusFilePath));
			File outputDir = new File(outDirPath);
			if (!outputDir.isDirectory()) {
				throw new IllegalStateException("This directory \"" + outputDir.getPath() + "\" is not a directory.");
			}
		
			// Execute Oquare for ech ontology in the corpus
			for (VersionInfo versionInfo : corpusInfo.getVersions()) {

				// Get the accronym
				final String targetVersionAcronnym = getAcronnym(versionInfo.getDescription());
				// Download the ontology
				File[] ontologyFiles = outputDir.listFiles(new FileFilter() {
					@Override
					public boolean accept(File arg0) {
						return arg0.getName().startsWith("ontology" + targetVersionAcronnym);
					}
				});
				File cTargetVersion = null;
				if (ontologyFiles.length == 1) {
					cTargetVersion = ontologyFiles[0];
				} else {
					cTargetVersion = IOManager.download("ontology" + targetVersionAcronnym, new URL(versionInfo.getUrl()));
				}
				// currentOntoPath = outputDir/accronym
				String currentOntoPath = IOManager.concatDirSubDir(outputDir.getPath(), versionInfo.getDescription());
				if (!IOManager.existsDir(currentOntoPath)) {
					IOManager.createDir(currentOntoPath);
					
					// Invoke the test
					File outputFile = new File(
							currentOntoPath + "oquareResult_" + targetVersionAcronnym + ".xml");

					// Extract the parameters according to the format...
					String params = "--ontology " + cTargetVersion.getPath() + " --outputFile " + outputFile.getPath()
							+ " --reasoner" + " ELK" + " --ontoName " + versionInfo.getDescription();

					RunOquare.main(params.split(" "));

					// Move the ontology file
					FileUtils.moveFile(cTargetVersion,
							new File(currentOntoPath + "ontology" + targetVersionAcronnym + ".owl"));
					// Dump version info into a file (required for dynamic analysis)
					CorpusInfo dumpNewCorpusInfo = new CorpusInfo();
					dumpNewCorpusInfo.addVersions(versionInfo);
					SaveAsXML.obj2file(dumpNewCorpusInfo, new File(currentOntoPath + "ontologyInfo.xml"));
				} else {
					System.out.println("Main - Dir. of '" + versionInfo.getDescription() + "' already processed");
				}
				
			} // End for VersionInfo versionInfo
			
			//Dynamic analysis
			System.out.println("Main - Setting up R environment");
			// ontoMetrics.R will contain frame_raw and frame_static tables
			String analysisPath = IOManager.concatDirSubDir(outDirPath, "R-analysis");
			//TODO QUITAR DELETE PARA VERSIÓN FINAL
			if (IOManager.existsDir(analysisPath)) {
				IOManager.deleteDir(analysisPath);
			}
			if (!IOManager.existsDir(analysisPath)) {
				IOManager.createDir(outDirPath, "R-analysis");
				//RUtils.INSTANCE.setROutputDirectory("C:\\Users\\Test\\workspace-jee\\oquare-versions\\eclipse-project\\oquare-versions\\test\\workspace\\02_workbench\\R-analysis\\");
				RUtils.INSTANCE.setROutputDirectory(analysisPath);
				String framesFile = analysisPath + "ontoMetrics.R";
				RMetricFramesCreator rmfc = new RMetricFramesCreator(outDirPath, framesFile);
				String framesRFile = rmfc.run();
//				System.out.println(framesRFile);
				RPipeline rPipeline = new RPipeline(outDirPath, framesRFile);
				rPipeline.run();
			} else {
				System.out.println("Main - Dir. of 'R-analysis' already processed");
			}
			
		} catch (Exception ex) {
			File errorFile = new File(outDirPath + File.separator + "error.txt");
			System.err.println(ex.getMessage());
			FileUtils.writeStringToFile(errorFile, ex.getMessage());
		}

	}

	public static String getAcronnym(String description) {
		String[] tokens = description.split(" - ");
		if (tokens.length != 0) {
			return tokens[0];
		}
		return description;
	}

	private static String getDescriptionOfParameters() {

		String strDescParam = "\n\n";
		strDescParam = strDescParam + "Check the parameters of the method." + "\n";
		strDescParam = strDescParam + "\t2. --targetCorpusFilePath XX: " + "\n";
		strDescParam = strDescParam + "\t3. --outDirPath XX: " + "\n";
		return strDescParam;

	}

}
