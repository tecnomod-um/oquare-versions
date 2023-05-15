package um.library.r;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.JAXBException;

import org.apache.commons.io.IOUtils;
import org.rosuda.REngine.REXP;
import org.rosuda.REngine.REXPFactor;
import org.rosuda.REngine.REXPGenericVector;
import org.rosuda.REngine.REXPInteger;
import org.rosuda.REngine.REXPMismatchException;
import org.rosuda.REngine.REXPString;
import org.rosuda.REngine.RList;
import org.rosuda.REngine.Rserve.RFileInputStream;

import um.gwt.shared.oquare.model.Oquare;
import um.library.r.connector.RMetric;
import um.library.r.connector.RUtils;
import um.library.r.connector.RemoteRConnector;
import um.library.xml.SaveAsXML;
import um.oquare.versions.tools.IOManager;

/*
 * - RServ start:
 * install.packages("Rserve")
 * library(Rserve)
 * Rserve(port = 8890, debug = T, args=" --RS-enable-remote --RS-enable-control")
 * - What process are using Rserve?
 * ps faux | grep Rserve
 * - How to allow external connections? 
 * Create a the file "/etc/Rserv.conf" with the following content:
 * --------------------
 * | remote enable    |
 * | plaintext enable |
 * --------------------
 */

public class RPipelineStabilityIndex implements IRPipeline {
	private final String stabilityIndexRFile = "resources/OQuaREmetrics-StabilityIndex-Clusters-Jaccard.R";
	// Variables: mainDir, subDir, figurename
	private final String stabilityIndexImagesRFile = "resources/OQuaREmetrics-StabilityIndex-Clusters-Jaccard-Images.R";
	
	private RemoteRConnector rConnector = null;
	private String framesRFile;
	private RUtils rUtils = RUtils.INSTANCE;
	private String dataPath = null;
	private HashMap<String, Oquare> oquareMap;
	
	public RPipelineStabilityIndex(String dataPath, String framesRFile) {
//		this.framesRFile = "C:\\Users\\Neo\\workspace-jee\\oquare-versions\\eclipse-project\\oquare-versions\\test\\workspace\\02_workbench\\R-analysis\\ontoMetrics.R";
//		this.framesRFile = this.framesRFile.replace("\\", "/");
		this.framesRFile = framesRFile.replace("\\", "/"); //TODO descomentar y quitar lo de arriba para la versión final
		this.dataPath = dataPath;
		oquareMap = new HashMap<String, Oquare>();
		importOquareFiles();
	}
	
	private void importOquareFiles() {
		Collection<Oquare> oquareList = IOManager.getOquareFromPath(dataPath);
		for (Oquare oquare : oquareList) {
			String ontology = oquare.getOquareGeneralInformation().getOntologyInformation().getOntologyVersion().getName();
			oquareMap.put(ontology, oquare);
		}
		
	}

	@Override
	public void run() throws RuntimeException {
		if (rConnector == null || !rConnector.isConnected()) {
			throw new RuntimeException("RPipelineStabilityIndex - No R connection defined yet");
		}
		System.out.println("RPipelineStabilityIndex - Dynamic Analysis");
		rConnector.voidEval(rConnector.rFileToString(framesRFile));
//		REXP res = rConnector.eval("frame_raw");
//		System.out.println(res.toDebugString());
		rConnector.voidEval(rConnector.rFileToString(stabilityIndexRFile));
		try {
			readDynamicValues();
		} catch (REXPMismatchException e) {
			e.printStackTrace();
			System.exit(1);
		}
		exportOquareMap();
		exportImages();
		rConnector = null;
	}
	
	private void addRMetric(String metric, String[] ontologyNames, double[] kValues) {
		for (int i = 0; i < ontologyNames.length; i++) {
			Oquare oquare = oquareMap.get(ontologyNames[i]);
			if (oquare != null) {
				oquare.setValueToMetric(metric, kValues[i]);
			} else {
				System.out.println(":( - " + ontologyNames[i]); //TODO cambiar por un throw
			}
		}
	}
	
	private void exportOquareMap() {
		String currentDir = IOManager.concatDirSubDir(rUtils.getROutputDirectory(), rUtils.R_STABILITY_INDEX_DIR);
		String resultsDir = null;
		if (!IOManager.existsDir(currentDir)) {
			IOManager.createDir(currentDir); // /StabilityIndex
			resultsDir = IOManager.concatDirSubDir(currentDir, rUtils.R_STABILITY_INDEX_RESULTS_DIR);
			if (!IOManager.existsDir(resultsDir)) {
				IOManager.createDir(resultsDir); // /StabilityIndex/OquareResults
			}
		}
		for (String ontoName : oquareMap.keySet()) {
			Oquare oquare = oquareMap.get(ontoName);
			String oquareName = oquare.getOquareGeneralInformation().getOntologyInformation().getOntologyVersion().getName();
			String fileName = "oquareResult_" + oquareName + ".xml";
			try {
				SaveAsXML.obj2file(oquare, new File(IOManager.concatDirFile(resultsDir, fileName)));
			} catch (JAXBException e) {
				e.printStackTrace();
			}
		}
	}
	
	private void exportImages() {
		String preloadedVariables = "mainDir=\"" + rUtils.R_TMP_MAIN_DIR + "\";"
				+ "subDir=\"" + rUtils.R_TMP_SUB_DIR + "\";";
		rConnector.voidEval(preloadedVariables);
		rConnector.voidEval(rConnector.rFileToString(stabilityIndexImagesRFile));
		REXP imgFilesREXP = rConnector.eval(rUtils.R_STABILITY_INDEX_IMGS);
		try {
			String remotePath = rUtils.R_TMP_MAIN_DIR + "/"
					+ rUtils.R_TMP_SUB_DIR + "/";
			String[] imgFiles = imgFilesREXP.asStrings();
			String currentDir = IOManager.concatDirSubDir(rUtils.getROutputDirectory(), rUtils.R_STABILITY_INDEX_DIR);
			if (!IOManager.existsDir(currentDir)) {
				IOManager.createDir(currentDir);
			}
			
			for (String fileName : imgFiles) {
				String filePath = remotePath + fileName;
				byte[] plotAsByteArray = rConnector.getRemoteFile(filePath);
				IOManager.writeData(currentDir, fileName, plotAsByteArray);
			}
		} catch (REXPMismatchException e) {
			e.printStackTrace();
		}
	}
	
	private void readDynamicValues() throws REXPMismatchException {
		REXP metricLength_rexp =  rConnector.eval("length(names.metr)");
		Integer metricLength = metricLength_rexp.asInteger();
		REXP todoEstable = rConnector.eval("todo.estable");
		RList todoEstabList = (RList) todoEstable.asList(); // todo.estab is a list of lists
		
		for (int i = 1; i <= metricLength; i++) { // in R first position is 1 not 0
			
			RList currentTodoEstab = ((REXPGenericVector) todoEstabList.get(i-1)).asList();
			REXPString nameMetricREXP = (REXPString) currentTodoEstab.get("name.metric");
			String nameMetric = nameMetricREXP.asStrings()[0]; // Metric name (e.g. ANOnto)
			REXPFactor nameOntoREXP = (REXPFactor) currentTodoEstab.get("name.ontology"); // Ontologies names (e.g. ADO, PPEO)
			
			RList nMetricList = ((REXPGenericVector) currentTodoEstab.get("n.metric")).asList();
			REXPInteger bspartREXP = (REXPInteger) nMetricList.get("bspart"); // K values, kvalue[0] == k value of ontology[0]
			
			addRMetric(nameMetric, nameOntoREXP.asStrings(), bspartREXP.asDoubles());
		}
	}

	@Override
	public void setRemoteRConnector(RemoteRConnector rConnector) {
		this.rConnector = rConnector;
	}
}
