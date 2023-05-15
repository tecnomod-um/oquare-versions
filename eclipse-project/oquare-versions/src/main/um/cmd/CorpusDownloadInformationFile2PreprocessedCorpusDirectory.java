package um.cmd;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.logging.Logger;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersion;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.library.cmdio.CmdInputOutput;
import um.library.regex.MyRegexParsers;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;

public class CorpusDownloadInformationFile2PreprocessedCorpusDirectory {

	private static final String CORPUS_VERSION_ONTOLOGY_INFO = "oquareVersionInfo.xml";

	public static void main(String[] args) throws Exception {

		try {
			Logger.getAnonymousLogger().info(
					"Executing the routine for preparing the calculate of the OQuare metrics "
							+ CmdInputOutput.toString(args));
			long time_start = System.currentTimeMillis();
			run(args);
			long time_end = System.currentTimeMillis();
			Logger.getAnonymousLogger().info(
					"Finish. Execution Time = " + (time_end - time_start)
							+ " msec");
		} catch (Exception ex) {
			Logger.getAnonymousLogger().severe(
					"ERROR found: \n" + Arrays.toString(ex.getStackTrace()));
			ex.printStackTrace();
			throw ex;
		}

	}

	public static void run(String[] args) throws IOException, JAXBException {

		// Compose all the parameters as a single line...
		String inputParameters = CmdInputOutput.toString(args);

		// Show the help...
		if ((args.length == 0) || (inputParameters.contains("--help"))) {
			System.out.println(getDescriptionOfParameters());
			System.exit(0);
		}

		// Extract the parameters according to the format...
		String corpusDownloadInformationFileStr = MyRegexParsers
				.extractInputParameter("corpusDownloadInformationFile",
						inputParameters);
		String outputCorpusDirectoryStr = MyRegexParsers.extractInputParameter(
				"outputCorpusDirectory", inputParameters);

		// PRECONDITIONS 1: check that the files are not null
		if (corpusDownloadInformationFileStr == null) {
			throw new IllegalArgumentException(
					"The parameter --corpusDownloadInformationFile is compulsory.");
		}
		if (outputCorpusDirectoryStr == null) {
			throw new IllegalArgumentException(
					"The parameter --outputCorpusDirectory is compulsory.");
		}

		// PRECONDITIONS 2: check that the files exist
		File corpusDownloadInformationFile = new File(
				corpusDownloadInformationFileStr);
		File outputCorpusDirectory = new File(outputCorpusDirectoryStr);
		if (!corpusDownloadInformationFile.exists()) {
			throw new IllegalArgumentException(
					"The parameter --corpusDownloadInformationFile must exist.");
		}
		if ((corpusDownloadInformationFile.exists())
				&& (!corpusDownloadInformationFile.isFile())) {
			throw new IllegalArgumentException(
					"The parameter --corpusDownloadInformationFile exist but is not a file.");
		}
		if (!outputCorpusDirectory.exists()) {
			throw new IllegalArgumentException(
					"The parameter --outputCorpusDirectory must exist.");
		}
		if ((outputCorpusDirectory.exists())
				&& (!outputCorpusDirectory.isDirectory())) {
			throw new IllegalArgumentException(
					"The parameter --extractOntoVerInfoFile exist but is not a directory.");
		}

		// STEP 1: load the file with information of the corpus
		CorpusDownloadInformation cdi = (CorpusDownloadInformation) LoadFromXML
				.file2obj(CorpusDownloadInformation.class,
						corpusDownloadInformationFile);
		for (OntologyVersionDownloadInformation ovdi : cdi.getSuccessesful()) {

			// STEP 1.1: get current ontology version
			OntologyVersion ov = ovdi.getOntologyVersion();

			// STEP 1.2: compose the output dir
			File currentCorpusDir = new File(outputCorpusDirectory
					+ File.separator + ov.getIdGlobal() + File.separator
					+ ov.getIdVersion());
			if (!currentCorpusDir.exists()) {
				if (!currentCorpusDir.mkdirs()) {
					throw new IllegalStateException("The directory "
							+ currentCorpusDir.getAbsolutePath()
							+ " could not been created.");
				}
			}

			// STEP 1.3: save the OntologyVersionDownloadedInfo
			File currentInfo = new File(currentCorpusDir + File.separator
					+ CORPUS_VERSION_ONTOLOGY_INFO);
			SaveAsXML.obj2file(ovdi, currentInfo);

		}

		// STEP 2: remove the ontology version from download information
		cdi.setSuccessesful(new LinkedList<OntologyVersionDownloadInformation>());

		// STEP 3: save the download information info without the successful
		// ontologies
		SaveAsXML.obj2file(cdi, new File(outputCorpusDirectory+File.separator+corpusDownloadInformationFile.getName()));

	}

	/**
	 * Describe the format of the parameters for this method
	 * 
	 * @return String describing the format of the parameters
	 */
	private static String getDescriptionOfParameters() {

		String strDescParam = "\n\n";
		strDescParam = strDescParam + "Check the parameters of the method."
				+ "\n";
		strDescParam = strDescParam
				+ "\t1. --corpusDownloadInformationFile XX: file with the information of the downloaded corpus"
				+ "\n";
		strDescParam = strDescParam
				+ "\t2. --outputCorpusDirectory YY: file with the information of an ontology version"
				+ "\n";

		return strDescParam;

	}

}
