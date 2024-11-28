package um.cmd;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.xml.bind.JAXBException;

import org.apache.commons.io.FileUtils;
import org.apache.commons.validator.routines.UrlValidator;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.MissingImportHandlingStrategy;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLOntologyIRIMapper;
import org.semanticweb.owlapi.model.OWLOntologyManager;

import um.gwt.shared.corpusgen.ontology.OntologyVersion;
import um.gwt.shared.corpusgen.ontology.OntologyVersionBioPortal;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.library.cmdio.CmdInputOutput;
import um.library.log.DefaultFileLogger;
import um.library.rdf.SaveAsRDF;
import um.library.regex.MyRegexParsers;
import um.library.xml.SaveAsXML;
import um.oquare.versions.tools.CalculateOquareMetrics;
import um.owlapi.utils.OWLUtils;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;

public class RunOquare {

	public static void main(String[] args) throws Exception {

		// The log information is store in a file
		DefaultFileLogger dl = new DefaultFileLogger();
		dl.loadLoggerConfiguration();
		
		try {
			System.out.println("Calculate OQuare metrics "+ CmdInputOutput.toString(args));
			long time_start = System.currentTimeMillis();
			run(args);
			long time_end = System.currentTimeMillis();
			System.out.println("Finish. Execution Time = " + (time_end - time_start)+ " msec");
		} catch (Exception ex) {
			System.err.println("ERROR found: \n" + Arrays.toString(ex.getStackTrace()));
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
		String ontologyStr = MyRegexParsers.extractInputParameter("ontology", inputParameters);
		String outputXMLFileStr = MyRegexParsers.extractInputParameter("outputFileXML", inputParameters);
		String outputRDFFileStr = MyRegexParsers.extractInputParameter("outputFileRDF", inputParameters);
		String reasonerStr = MyRegexParsers.extractInputParameter("reasoner", inputParameters);
		String ontoName = MyRegexParsers.extractInputParameter("ontoName", inputParameters);
		
		// PRECONDITIONS 1: check that the files are not null
		if (ontologyStr == null) {
			throw new IllegalArgumentException("The parameter --ontology can not be null.");
		}

		// PRECONDITIONS 2: check that parameters are right
		if ( ! UrlValidator.getInstance().isValid(ontologyStr) ) {
			File ontologyFile = new File(ontologyStr);
			if ( ! ontologyFile.exists() ) {
				throw new IllegalArgumentException("The file specified in --ontology "+ontologyFile.getAbsolutePath()+" does not exist.");
			}
		}
//		if ( outputXMLFileStr != null ) {
//			File outputFile = new File(outputXMLFileStr);
//			if ( outputFile.exists() ) {
//				throw new IllegalArgumentException("The file specified in --outputFile "+outputFile.getAbsolutePath()+" already exists.");
//			}
//		}
		ReasonerType reasoner = ReasonerType.HERMIT;
		if ( reasonerStr != null ) {
			boolean isValid = false;
			if ( reasonerStr.toLowerCase().compareTo("elk") == 0 ) {
				isValid = true;
				reasoner = ReasonerType.ELK;
			}
			if ( reasonerStr.toLowerCase().compareTo("hermit") == 0 ) {
				isValid = true;
				reasoner = ReasonerType.HERMIT;
			}
			if ( ! isValid ) {
				throw new IllegalArgumentException("The file specified in --reasoner is not valid. Values \"ELK\" or \"HERMIT\" are valid.");
			}
		}
		
		// STEP 1: calculate the OQuare metrics
		try {
						
			long timeStart, timeEnd;
			
			// STEP 1: calculate metrics
			timeStart = System.currentTimeMillis();
			OntologyVersionDownloadInformation ovdi = getOvdi(ontologyStr);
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
			um.gwt.shared.oquare.model.Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(ovdi, TypeOfProcessing.OWLAPI, reasoner, inferenceTypes);
			timeEnd = System.currentTimeMillis();
			System.err.println("Oquare metrics calculated in "+(timeEnd-timeStart)+" msec.");
			// STEP 2: save the oquare metrics result
			File outputXMLFile = null;
			if ( outputXMLFileStr == null ) {
				outputXMLFile = File.createTempFile("oquareResults", ".xml");
			}
			else {
				oquareMetrics.getOquareGeneralInformation().getOntologyInformation().getOntologyVersion().setName(ontoName);
				outputXMLFile = new File(outputXMLFileStr);
			}
			SaveAsXML.obj2file(oquareMetrics, outputXMLFile); 
			System.err.println("Results in xml saved in: \"" + outputXMLFile.getAbsolutePath() + "\".");
			
			if (outputRDFFileStr != null) {
				File outputRDFFile = new File(outputRDFFileStr);
				SaveAsRDF.save(oquareMetrics, outputRDFFile);
				System.err.println("Results in rdf saved in: \"" + outputRDFFile.getAbsolutePath() + "\".");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
			System.err.println("Error: \"" + ex.getMessage() + "\".");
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
				+ "\t1. --ontology: url or file with the ontology source"
				+ "\n";
		strDescParam = strDescParam
				+ "\t2. --outputFileXML YY (optional): output xml file where the OQuare quality scores will be saved"
				+ "\n";
		strDescParam = strDescParam
				+ "\t2. --outputFileRDF YY (optional): output rdf file where the OQuare quality scores will be saved"
				+ "\n";
		strDescParam = strDescParam
				+ "\t3. --reasoner YY (optional): by default HERMIT. Values {HERMIT, ELK}"
				+ "\n";

		return strDescParam;

	}
	
	private static OntologyVersionDownloadInformation getOvdi (String ontologyPath) throws IOException{
		OWLOntology ontology = null;
		try {
			OWLOntologyManager  ontologyManager = OWLManager.createConcurrentOWLOntologyManager();
			OWLOntologyIRIMapper iriMapper = OWLUtils.getIRIMapper(ontologyPath);
			if (iriMapper != null) {
				ontologyManager.getIRIMappers().add(iriMapper);
			}
			/* Prevent exceptions when an import cannot be loaded*/
			ontologyManager.getOntologyConfigurator().setMissingImportHandlingStrategy(MissingImportHandlingStrategy.SILENT);
			ontology = ontologyManager.loadOntologyFromOntologyDocument(new File(ontologyPath));
		} catch (OWLOntologyCreationException e) {
			ontology = null;
		}
		
		// Create ontology version
		String idGlobal = getOntologyIRI(ontology);
		String idVersion =getOntologyVersionIRI(ontology);
		String name = "--";
		String url = "--";
		Date date = new Date(System.currentTimeMillis());
		String commiter = "--";
		String format = "--";
		String description = "--";
		String contactEmail = "--"; 
		String homePage = "--";
		OntologyVersion oVersion = new OntologyVersionBioPortal(idGlobal, idVersion, name, url, date, commiter, format, description, contactEmail, homePage);
		
		// Preprocess the ontology
		File ontologyFile = new File(ontologyPath);
		if ( UrlValidator.getInstance().isValid(ontologyPath) ) {
			ontologyFile = File.createTempFile("ontology", "");
			FileUtils.copyURLToFile(new URL(ontologyPath), ontologyFile);
		}
		
		// Create the Download information file
		OntologyVersionDownloadInformation ovdi = new OntologyVersionDownloadInformation(oVersion, ontologyFile.getAbsolutePath());
		return ovdi;
	}
	


	private static String getOntologyVersionIRI(OWLOntology ontology) {
		if (ontology.getOntologyID().getVersionIRI().isPresent()) {
			return ontology.getOntologyID().getVersionIRI().get().toString();
		}
		return "--";
	}
	
	private static String getOntologyIRI(OWLOntology ontology) {
		if (ontology.getOntologyID().getOntologyIRI().isPresent()) {
			return ontology.getOntologyID().getOntologyIRI().get().toString();
		}
		return "--";
	}
	
}
