package um.cmd;

import java.io.File;

import um.library.cmdio.CmdInputOutput;
import um.library.log.DefaultConsoleLoggger;
import um.library.log.DefaultFileLogger;
import um.library.log.LoggerInitialization;
import um.library.log.MultipleLogger;
import um.library.regex.MyRegexParsers;
import um.library.xml.LoadFromXML;
import um.oquare.versions.corpus.info.CorpusInfoList;

public class CreateCorpus {
	
	public static void main(String[] args) throws Exception {

		// CREATE THE LOG TO A FILE
		DefaultConsoleLoggger dcl = new DefaultConsoleLoggger();
		DefaultFileLogger dfl = new DefaultFileLogger();
		LoggerInitialization[] li = new LoggerInitialization[2];
		li[0] = dcl;
		li[1] = dfl;
		MultipleLogger ml = new MultipleLogger(li);
		ml.loadLoggerConfiguration();
		
		// Compose all the parameters as a single line...
		String inputParameters = CmdInputOutput.toString(args);

		// Show the help...
		if ((args.length == 0) || (inputParameters.contains("--help"))) {
			System.out.println(getDescriptionOfParameters());
			System.exit(0);
		}

		// Extract the parameters according to the format...
		String outputDirectoryStr = MyRegexParsers.extractInputParameter("outputDirectory", inputParameters);
		String corpus_info_file_pathStr = MyRegexParsers.extractInputParameter("corpus_info_file_path",inputParameters);

		// Check outputdir parameter preconditions
		if (outputDirectoryStr == null) {
			throw new IllegalArgumentException("The parameter --outputDirectory is compulsory.");
		}
		File outputDirectory = new File(outputDirectoryStr);
		if ((outputDirectory.exists()) && (!outputDirectory.isDirectory())) {
			throw new IllegalArgumentException("The directory \""+ outputDirectory.getAbsolutePath()+ "\" exists but it is not a directory.");
		}

		// Check sourceforge1_corpus_info_file_pathStr
		if (corpus_info_file_pathStr == null) {
			throw new IllegalArgumentException("The parameter --corpus_info_file_path is compulsory.");
		}
		File corpus_info_file_path = new File(corpus_info_file_pathStr);
		if ((!corpus_info_file_path.exists())) {
			throw new IllegalArgumentException("The file \""+ corpus_info_file_pathStr + "\" must exist.");
		} else if ((corpus_info_file_path.exists()) && (corpus_info_file_path.isDirectory())) {
			throw new IllegalArgumentException("The file \""+ corpus_info_file_pathStr+ "\" exist and it is a directory.");
		}

		// STEP 1: obtain the list of URL from we extract the corpus
		CorpusInfoList cl = (CorpusInfoList) LoadFromXML.file2obj(CorpusInfoList.class, corpus_info_file_path);

		// STEP 2: obtain the ontologies
		cl.createCorpusXMLFiles(outputDirectory);

	}

	/**
	 * Describe the format of the parameters for this method
	 * 
	 */
	private static String getDescriptionOfParameters() {

		String strDescParam = "\n\n";
		strDescParam = strDescParam + "Check the parameters of the method."
				+ "\n";
		strDescParam = strDescParam
				+ "\t1. --outputDirectory XX: directory where the files with the corpus are saved"
				+ "\n"
				+ "\t2. --corpus_info_file_path XX: file with the XML with the information of the corpus to create"
				+ "\n";

		return strDescParam;

	}

}
