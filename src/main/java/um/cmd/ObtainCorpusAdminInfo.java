package um.cmd;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import javax.xml.bind.JAXBException;

//import um.corpus.Corpus;
import um.gwt.shared.corpusgen.ontology.Ontology;
import um.gwt.shared.corpusgen.ontology.OntologyVersion;
import um.library.cmdio.CmdInputOutput;
import um.library.log.DefaultConsoleLoggger;
import um.library.log.DefaultFileLogger;
import um.library.log.LoggerInitialization;
import um.library.log.MultipleLogger;
import um.library.regex.MyRegexParsers;
import um.library.xml.LoadFromXML;

public class ObtainCorpusAdminInfo {
	
	public static void main(String[] args) throws JAXBException, IOException {
		System.out.println("Esta clases ha sido deshabilitada.");
		System.exit(-1);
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
		String corpusXmlFilePathStr = MyRegexParsers.extractInputParameter("corpusXmlFilePath", inputParameters);

		// Check corpusXmlFilePathStr
		if (corpusXmlFilePathStr == null) {
			throw new IllegalArgumentException("The parameter --corpusXmlFilePathStr is compulsory.");
		}
		File corpusXmlFilePath = new File(corpusXmlFilePathStr);
		if ((!corpusXmlFilePath.exists())) {
			throw new IllegalArgumentException("The file \""+ corpusXmlFilePath + "\" must exist.");
		} else if ((corpusXmlFilePath.exists()) && (corpusXmlFilePath.isDirectory())) {
			throw new IllegalArgumentException("The file \""+corpusXmlFilePath+"\" exist and it is a directory.");
		}

		// STEP 1: load the corpus file
		/*Corpus corpus = (Corpus) LoadFromXML.file2obj(Corpus.class, corpusXmlFilePath);
		for ( Ontology o : corpus.getOntologies() ) {
			System.out.println("- Ontology: "+o.toString());
			System.out.println("\t-Versions: "+o.getVersions().size());
			Date initDate = null, finalDate = null;
			for ( OntologyVersion v : o.getVersions() ) {
				if ( ( initDate == null ) && ( finalDate == null ) ) {
					initDate = v.getDate();
					finalDate = v.getDate();
				}
				else {
					if ( v.getDate().before(initDate) ) {
						initDate = v.getDate();
					}
					if ( v.getDate().after(finalDate ) ) {
						finalDate = v.getDate();
					}
				}
			}
			System.out.println("\t-InitDate: "+initDate);
			System.out.println("\t-FinalDate: "+finalDate);
		}*/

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
				+ "\t1. --corpusXmlFilePath XX: file with the XML with the information of the corpus to create"
				+ "\n";

		return strDescParam;

	}

}
