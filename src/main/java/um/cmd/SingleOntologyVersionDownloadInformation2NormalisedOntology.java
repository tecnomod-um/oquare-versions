package um.cmd;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Set;
import java.util.logging.Logger;

import javax.xml.bind.JAXBException;

import org.coode.owlapi.manchesterowlsyntax.ManchesterOWLSyntaxOntologyFormat;
import org.coode.owlapi.obo.parser.OBOOntologyFormat;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.io.OWLFunctionalSyntaxOntologyFormat;
import org.semanticweb.owlapi.io.OWLXMLOntologyFormat;
import org.semanticweb.owlapi.io.RDFXMLOntologyFormat;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyManager;

import oquare.modification.TypeOfNormalisation;
import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.library.cmdio.CmdInputOutput;
import um.library.log.DefaultFileLogger;
import um.library.regex.MyRegexParsers;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.owlapiextension.OWLApiExtension;
import um.owlapiextension.normalisation.OWLOntologyNormaliser;
import um.owlapiextension.normalisation.RemoveObsoleteClasses;

public class SingleOntologyVersionDownloadInformation2NormalisedOntology {

	public static void main(String[] args) throws Exception {

		// The log informatin is store in a file
		DefaultFileLogger dl = new DefaultFileLogger();
		dl.loadLoggerConfiguration();
		
		try {
			Logger.getAnonymousLogger().info(
					"Executing the routine for normalising the ontology file "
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
		String extractOntoVerInfoFileStr = MyRegexParsers
				.extractInputParameter("extractOntoVerInfoFile",
						inputParameters);
		String corpusDownloadInformationFileStr = MyRegexParsers
				.extractInputParameter("corpusDownloadInformationFile",
						inputParameters);
		String typeOfNormalisationStr = MyRegexParsers
				.extractInputParameter("typeOfNormalisation",
						inputParameters);
		String ontologyOutputformatStr = MyRegexParsers
				.extractInputParameter("ontologyOutputformat",
						inputParameters);
		String checkOutputFileStr = MyRegexParsers
				.extractInputParameter("checkOutputFile",
						inputParameters);
		
		// PRECONDITIONS 1: check that the files are not null
		if (corpusDownloadInformationFileStr == null) {
			throw new IllegalArgumentException(
					"The parameter --corpusDownloadInformationFile can not be null.");
		}
		if (extractOntoVerInfoFileStr == null) {
			throw new IllegalArgumentException(
					"The parameter --extractOntoVerInfoFile can not be null.");
		}
		if (typeOfNormalisationStr == null) {
			throw new IllegalArgumentException(
					"The parameter --typeOfNormalisation can not be null.");
		}

		// PRECONDITIONS 2: check that the type of processing is rigth
		TypeOfNormalisation typeOfNormalisation = null;
		if ( typeOfNormalisationStr.trim().toLowerCase().compareTo("remove_deprecated_classes") == 0 ) {
			typeOfNormalisation = TypeOfNormalisation.REMOVE_DEPRECATED_CLASSES;
		}
		else {
			throw new IllegalArgumentException(
					"The parameter --typeOfNormalisation must be \"REMOVE_DEPRECATED_CLASSES\"");
		}
		
		// PRECONDITIONS 3: check that the files exist
		File corpusDownloadInformationFile = new File(
				corpusDownloadInformationFileStr);
		File extractOntoVerInfoFile = new File(extractOntoVerInfoFileStr);
		if (!corpusDownloadInformationFile.exists()) {
			throw new IllegalArgumentException(
					"The parameter --corpusDownloadInformationFile must exist.");
		}
		if ((corpusDownloadInformationFile.exists())
				&& (!corpusDownloadInformationFile.isFile())) {
			throw new IllegalArgumentException(
					"The parameter --corpusDownloadInformationFile exist but is not a file.");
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

		// PRECONDITIONS 4: check that the ontology format exits
		um.owlapiextension.formats.OWLOntologyFormat ontologyOutputFormat = null;
		if ( ontologyOutputformatStr != null ) {
			if ( ontologyOutputformatStr.toLowerCase().compareTo(um.owlapiextension.formats.OWLOntologyFormat.ManchesterOWLSyntaxOntologyFormat.toString().toLowerCase()) == 0 ) {
				ontologyOutputFormat = um.owlapiextension.formats.OWLOntologyFormat.ManchesterOWLSyntaxOntologyFormat;
			}
			if ( ontologyOutputformatStr.toLowerCase().compareTo(um.owlapiextension.formats.OWLOntologyFormat.OWLFunctionalSyntaxOntologyFormat.toString().toLowerCase()) == 0 ) {
				ontologyOutputFormat = um.owlapiextension.formats.OWLOntologyFormat.OWLFunctionalSyntaxOntologyFormat;
			}
			if ( ontologyOutputformatStr.toLowerCase().compareTo(um.owlapiextension.formats.OWLOntologyFormat.OWLTutorialSyntaxOntologyFormat.toString().toLowerCase()) == 0 ) {
				ontologyOutputFormat = um.owlapiextension.formats.OWLOntologyFormat.OWLTutorialSyntaxOntologyFormat;
			}
			if ( ontologyOutputformatStr.toLowerCase().compareTo(um.owlapiextension.formats.OWLOntologyFormat.OWLXMLOntologyFormat.toString().toLowerCase()) == 0 ) {
				ontologyOutputFormat = um.owlapiextension.formats.OWLOntologyFormat.OWLXMLOntologyFormat;
			}
					
			if ( ontologyOutputformatStr.toLowerCase().compareTo(um.owlapiextension.formats.OWLOntologyFormat.RDFXMLOntologyFormat.toString().toLowerCase()) == 0 ) {
				ontologyOutputFormat = um.owlapiextension.formats.OWLOntologyFormat.RDFXMLOntologyFormat;
			}
			if ( ontologyOutputformatStr.toLowerCase().compareTo(um.owlapiextension.formats.OWLOntologyFormat.OBOOntologyFormat.toString().toLowerCase()) == 0 ) {
				ontologyOutputFormat = um.owlapiextension.formats.OWLOntologyFormat.OBOOntologyFormat;
			}		
		}
		
		// PRECONDITIONS 5: check ontology output file
		Boolean checkOutputFile = false;
		if ( checkOutputFileStr != null ) {
			if ( checkOutputFileStr.toLowerCase().compareTo("false") == 0 ) {
				checkOutputFile = false;
			}
			else if ( checkOutputFileStr.toLowerCase().compareTo("true") == 0 ) {
				checkOutputFile = true;
			}
			else {
				throw new IllegalArgumentException(
						"The parameter --checkOutputFile must be \"true\" or \"false\".");
			}
		}
		
		// STEP 1: load the downloadInfo.xml.
		CorpusDownloadInformation cdi = (CorpusDownloadInformation) LoadFromXML
				.file2obj(CorpusDownloadInformation.class,
						corpusDownloadInformationFile);

		// STEP 2: load the ontology information
		OntologyVersionDownloadInformation ovdi = (OntologyVersionDownloadInformation) LoadFromXML
				.file2obj(OntologyVersionDownloadInformation.class,
						extractOntoVerInfoFile);

		// STEP 3: apply the normalisation
		try {
			// STEP 1: load the ontology
			File oPathFile = new File(ovdi.getLocalPath());
			OWLOntology o = OWLApiExtension.loadOWLOntology(oPathFile.getAbsolutePath());

			// STEP 2: create the normaliser
			OWLOntologyNormaliser n = null;
			if ( typeOfNormalisation == TypeOfNormalisation.REMOVE_DEPRECATED_CLASSES ) {
				n = new RemoveObsoleteClasses(true);	
			}
			
			// STEP 3: normalise it and register information of the normalisation
			String normalisationComment = Calendar.getInstance().getTime()+" - "+n.normalise(o);;
			
			// STEP 4: save the ontology
			String outputPath = extractOntoVerInfoFile.getParent() + File.separator + oPathFile.getName();
			File outputOquareResultsFile = new File(outputPath);
			if ( ontologyOutputFormat == null ) {
				o.getOWLOntologyManager().saveOntology(o, new FileOutputStream(outputOquareResultsFile));
			}
			else {
				org.semanticweb.owlapi.model.OWLOntologyFormat format = null;
				if (ontologyOutputFormat == um.owlapiextension.formats.OWLOntologyFormat.ManchesterOWLSyntaxOntologyFormat ) {
					format = new ManchesterOWLSyntaxOntologyFormat();
				}
				else if (ontologyOutputFormat == um.owlapiextension.formats.OWLOntologyFormat.OWLFunctionalSyntaxOntologyFormat ) {
					format = new OWLFunctionalSyntaxOntologyFormat();  
				}
				/*else if (ontologyOutputFormat == OWLOntologyFormat.OWLTutorialSyntaxOntologyFormat) {
					format = new OWLTutorialSyntaxOntologyFormat();
				}*/
				else if (ontologyOutputFormat == um.owlapiextension.formats.OWLOntologyFormat.OWLXMLOntologyFormat) {
					format = new OWLXMLOntologyFormat();
				}
				else if (ontologyOutputFormat == um.owlapiextension.formats.OWLOntologyFormat.RDFXMLOntologyFormat) {
					format = new RDFXMLOntologyFormat();
				}
				else if (ontologyOutputFormat == um.owlapiextension.formats.OWLOntologyFormat.OBOOntologyFormat) {
					format = new OBOOntologyFormat();
				}
				o.getOWLOntologyManager().saveOntology(o, format, new FileOutputStream(outputOquareResultsFile));
				
				// Check if the ontology can be loaded again if this option is available
				if ( checkOutputFile ) {
					// Clean the previous manager
					Set<OWLOntology> ontologies = o.getOWLOntologyManager().getOntologies();
					for ( OWLOntology ontology : ontologies ) {
						o.getOWLOntologyManager().removeOntology(ontology);
					}
					System.gc();
					// Load the stored ontology
					OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
			        manager.loadOntologyFromOntologyDocument(new FileInputStream(outputOquareResultsFile));
				}
				
			}
			
			// STEP 5: register the information in the CorpusDownloadInformation
			OntologyVersionDownloadInformation covdo = new OntologyVersionDownloadInformation(
					ovdi.getOntologyVersion(),
					outputOquareResultsFile.getAbsolutePath());
			covdo.addComment(normalisationComment);
			cdi.getSuccessesful().add(covdo);

			// STEP 6: register in the log
			Logger.getAnonymousLogger()
					.info("Ontology normalisation done in: \""
							+ outputOquareResultsFile.getAbsolutePath() + "\".");

			// STEP 7: save the CorpusDownloadInformation that contain the
			// result of this
			SaveAsXML.obj2file(cdi, corpusDownloadInformationFile);

			// STEP 8: if the execution is correct remove the Oquare version information
			if ( ! extractOntoVerInfoFile.delete() ) {
				throw new IllegalStateException("The file \""+extractOntoVerInfoFile.getAbsolutePath()+"\" could not been deleted.");
			}
			
			// STEP 9: return the file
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
			Logger.getAnonymousLogger().info(
					"ERROR: the oquare metrics could not been calculated: \""
							+ ex.getMessage() + "\".");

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
				+ "\t3. --typeOfNormalisation {REMOVE_DEPRECATED_CLASSES}: indicate the type of process to apply"
				+ "\n";
		strDescParam = strDescParam
				+ "\t4. --ontologyOutputformat {ManchesterOWLSyntaxOntologyFormat, OWLFunctionalSyntaxOntologyFormat, OWLTutorialSyntaxOntologyFormat, OWLXMLOntologyFormat, RDFXMLOntologyFormat, OBOOntologyFormat}: indicate the type of process to apply"
				+ "\n";
		strDescParam = strDescParam
				+ "\t4. --checkOutputFile {true, false}: try to load the normalised file, by default false"
				+ "\n";
		
		return strDescParam;

	}

}
