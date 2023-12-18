package um.cmd;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.library.cmdio.CmdInputOutput;
import um.library.log.DefaultFileLogger;
import um.library.regex.MyRegexParsers;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.oquare.versions.tools.CalculateOquareMetrics;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

public class SingleOntologyVersionDownloadInformation2OquareMetrics {

	private static final String OQUARE_RESULTS_FILE = "oquareResults.xml";

	public static void main(String[] args) throws Exception {

		// The log informatin is store in a file
//		DefaultFileLogger dl = new DefaultFileLogger();
//		dl.loadLoggerConfiguration();
		
		try {
			Logger.getLogger(SingleOntologyVersionDownloadInformation2OquareMetrics.class.getName()).info("Executing the routine for calcualting the OQuare metrics "+ CmdInputOutput.toString(args));
			//Logger.getAnonymousLogger().info("Executing the routine for calcualting the OQuare metrics "+ CmdInputOutput.toString(args));
			long time_start = System.currentTimeMillis();
			run(args);
			long time_end = System.currentTimeMillis();
			Logger.getAnonymousLogger().info("Finish. Execution Time = " + (time_end - time_start)+ " msec");
		} catch (Exception ex) {
			Logger.getAnonymousLogger().severe("ERROR found: \n" + Arrays.toString(ex.getStackTrace()));
			ex.printStackTrace();
			throw ex;
		}

	}

	public static File run(String[] args) throws IOException,
			JAXBException {

		// Compose all the parameters as a single line...
		String inputParameters = CmdInputOutput.toString(args);

		// Show the help...
		if ((args.length == 0) || (inputParameters.contains("--help"))) {
			System.out.println(getDescriptionOfParameters());
			System.exit(0);
		}

		// Extract the parameters according to the format...
		String extractOntoVerInfoFileStr = MyRegexParsers.extractInputParameter("extractOntoVerInfoFile", inputParameters);
		String corpusDownloadInformationFileStr = MyRegexParsers.extractInputParameter("corpusDownloadInformationFile", inputParameters);
		String typeOfProcessingStr = MyRegexParsers.extractInputParameter("typeOfProcessing", inputParameters);

		// PRECONDITIONS 1: check that the files are not null
		if (corpusDownloadInformationFileStr == null) {
			throw new IllegalArgumentException("The parameter --corpusDownloadInformationFile can not be null.");
		}
		if (extractOntoVerInfoFileStr == null) {
			throw new IllegalArgumentException("The parameter --extractOntoVerInfoFile can not be null.");
		}
		if (typeOfProcessingStr == null) {
			throw new IllegalArgumentException("The parameter --typeOfProcessing can not be null.");
		}

		// PRECONDITIONS 2: check that the type of processing is rigth
		TypeOfProcessing typeOfProcessing = null;
		if ( typeOfProcessingStr.trim().toLowerCase().compareTo("jena") == 0 ) {
			typeOfProcessing = TypeOfProcessing.JENA;
		}
		else if ( typeOfProcessingStr.trim().toLowerCase().compareTo("owlapi") == 0) {
			typeOfProcessing = TypeOfProcessing.OWLAPI;
		}
		else {
			throw new IllegalArgumentException("The parameter --typeOfProcessing must be \"JENA\" or \"OWLAPI\"");
		}
		
		// PRECONDITIONS 3: check that the files exist
		File corpusDownloadInformationFile = new File(
				corpusDownloadInformationFileStr);
		File extractOntoVerInfoFile = new File(extractOntoVerInfoFileStr);
		if (!corpusDownloadInformationFile.exists()) {
			throw new IllegalArgumentException("The parameter --corpusDownloadInformationFile must exist.");
		}
		if ((corpusDownloadInformationFile.exists()) && (!corpusDownloadInformationFile.isFile())) {
			throw new IllegalArgumentException("The parameter --corpusDownloadInformationFile exist but is not a file.");
		}
		if (!extractOntoVerInfoFile.exists()) {
			throw new IllegalArgumentException(
					"The parameter --extractOntoVerInfoFile must exist.");
		}
		if ((extractOntoVerInfoFile.exists())
				&& (!extractOntoVerInfoFile.isFile())) {
			throw new IllegalArgumentException(
					"The parameter --extractOntoVerInfoFile exist but is not a file.");
		}

		// STEP 1: load the downloadInfo.xml.
		CorpusDownloadInformation cdi = (CorpusDownloadInformation) LoadFromXML
				.file2obj(CorpusDownloadInformation.class,
						corpusDownloadInformationFile);

		// STEP 2: load the ontology information
		OntologyVersionDownloadInformation ovdi = (OntologyVersionDownloadInformation) LoadFromXML.file2obj(OntologyVersionDownloadInformation.class, extractOntoVerInfoFile);

		// STEP 3: calculate the OQuare metrics
		try {
			// STEP 1: calculate OQuare metrics
			List<String> inferenceTypes = new ArrayList<String>();
			inferenceTypes.add("CLASS_ASSERTIONS ");
			inferenceTypes.add("CLASS_HIERARCHY");
			inferenceTypes.add("DATA_PROPERTY_ASSERTIONS");
			inferenceTypes.add("DATA_PROPERTY_HIERARCHY");
			inferenceTypes.add("DIFFERENT_INDIVIDUALS");
			inferenceTypes.add("DISJOINT_CLASSES");
			inferenceTypes.add("OBJECT_PROPERTY_ASSERTIONS");
			inferenceTypes.add("OBJECT_PROPERTY_HIERARCHY	");
			inferenceTypes.add("SAME_INDIVIDUAL");
			Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(ovdi, typeOfProcessing, ReasonerType.HERMIT, inferenceTypes);

			// STEP 3: save the oquare metrics result
			File outputOquareResultsFile = new File(extractOntoVerInfoFile.getParent() + File.separator + OQUARE_RESULTS_FILE);
			SaveAsXML.obj2file(oquareMetrics, outputOquareResultsFile);

			// STEP 4: register the information in the CorpusDownloadInformation
			OntologyVersionDownloadInformation covdo = new OntologyVersionDownloadInformation(ovdi.getOntologyVersion(), outputOquareResultsFile.getAbsolutePath());
			cdi.getSuccessesful().add(covdo);

			// STEP 5: register in the log
			Logger.getAnonymousLogger().info("Oquare metrics calculated in: \"" + outputOquareResultsFile.getAbsolutePath() + "\".");

			// STEP 6: save the CorpusDownloadInformation that contain the
			// result of this
			SaveAsXML.obj2file(cdi, corpusDownloadInformationFile);

			// STEP 7: if the execution is correct remove the Oquare version information
			if ( ! extractOntoVerInfoFile.delete() ) {
				throw new IllegalStateException("The file \""+extractOntoVerInfoFile.getAbsolutePath()+"\" could not been deleted.");
			}
			
			// STEP 8: return the file
			return outputOquareResultsFile;

		} catch (Exception ex) {

			ex.printStackTrace();

			// STEP 1: register the information in the CorpusDownloadInformation
			OntologyVersionDownloadInformation covdo = new OntologyVersionDownloadInformation(ovdi.getOntologyVersion(), ex.getMessage());
			
			// STEP 2: check if there is already an error register
			for ( OntologyVersionDownloadInformation currentError : cdi.getError() ) {
				if ( currentError.getOntologyVersion().getIdGlobal().compareTo(covdo.getOntologyVersion().getIdGlobal()) == 0 ) {
					if ( currentError.getOntologyVersion().getIdVersion().compareTo(covdo.getOntologyVersion().getIdVersion()) == 0 ) {
						cdi.getError().remove(currentError);
						break;
					}
				}
			}
			
			// STEP 3: register the error information
			cdi.getError().add(covdo);

			// STEP 4: register in the log
			Logger.getAnonymousLogger().info("ERROR: the oquare metrics could not been calculated: \""+ ex.getMessage() + "\".");

			// STEP 5: save the CorpusDownloadInformation that contain the
			// result of this
			SaveAsXML.obj2file(cdi, corpusDownloadInformationFile);
			
			return null;

		}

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
				+ "\t2. --extractOntoVerInfoFile YY: file with the information of an ontology version"
				+ "\n";
		strDescParam = strDescParam
				+ "\t3. --typeOfProcessing {JENA, OWLAPI}: choose the library to process the ontology"
				+ "\n";

		return strDescParam;

	}

}
