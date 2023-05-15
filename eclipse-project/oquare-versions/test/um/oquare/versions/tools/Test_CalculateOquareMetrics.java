package um.oquare.versions.tools;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareGeneralInformation;
import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.library.resources.ResourceInJarAsFile;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.oquare.beans.Test_OquareGeneralInformation;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

public class Test_CalculateOquareMetrics {

	private static final String PIZZA_ONTOLOGY_PATH = "./resources/pizza_consistent.owl";
	private static final String DENDITRIC_ONTOLOGY_PATH = "./resources/pizza_consistent.owl";
	private static final String OBO_ONTOLOGY_PATH = "./resources/corpus_001_BiologicalImagingMethods.xml/1/1.1/1.1.1.obo";
	private static final String ZEBRA_FISH = "./resources/43.1.1.obo.txt";
	
	private static OquareGeneralInformation fakeOdvi = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws JAXBException {
		Test_OquareGeneralInformation.oneTimeSetUp();
		fakeOdvi = (OquareGeneralInformation) LoadFromXML.string2obj(OquareGeneralInformation.class, Test_OquareGeneralInformation.xmlValue);
	}
	
	@Test
	public void test_pizza_Owlapi () throws UnsupportedEncodingException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		// STEP 1: obtain the ontology path
		File ontology = ResourceInJarAsFile.getResource(PIZZA_ONTOLOGY_PATH);
		
		// STEP 2: calculate OQuare metrics
		fakeOdvi.getOntologyInformation().setLocalPath(ontology.getPath());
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
		Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(fakeOdvi.getOntologyInformation(), TypeOfProcessing.OWLAPI, ReasonerType.HERMIT, inferenceTypes);
				
		// STEP 3: save as XML
		System.out.println(SaveAsXML.obj2string(oquareMetrics));
		
	}
	
	@Test
	public void test_pizza_Jena () throws UnsupportedEncodingException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		// STEP 1: obtain the ontology path
		File ontology = ResourceInJarAsFile.getResource(PIZZA_ONTOLOGY_PATH);
	
		// STEP 2: calculate OQuare metrics
		fakeOdvi.getOntologyInformation().setLocalPath(ontology.getPath());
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
		Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(fakeOdvi.getOntologyInformation(), TypeOfProcessing.JENA, ReasonerType.HERMIT, inferenceTypes);
				
		// STEP 3: save as XML
		System.out.println(SaveAsXML.obj2string(oquareMetrics));
		
	}
	
	@Test
	public void test_denditric_Owlapi () throws UnsupportedEncodingException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		// STEP 1: obtain the ontology path
		File ontology = ResourceInJarAsFile.getResource(DENDITRIC_ONTOLOGY_PATH);
		
		// STEP 2: calculate OQuare metrics
		fakeOdvi.getOntologyInformation().setLocalPath(ontology.getPath());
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
		Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(fakeOdvi.getOntologyInformation(), TypeOfProcessing.OWLAPI, ReasonerType.ELK, inferenceTypes);
				
		// STEP 3: save as XML
		System.out.println(SaveAsXML.obj2string(oquareMetrics));
		
	}
	
	@Test
	public void test_denditric_Jena () throws UnsupportedEncodingException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		// STEP 1: obtain the ontology path
		File ontology = ResourceInJarAsFile.getResource(DENDITRIC_ONTOLOGY_PATH);
		
		// STEP 2: calculate OQuare metrics
		fakeOdvi.getOntologyInformation().setLocalPath(ontology.getPath());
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
		Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(fakeOdvi.getOntologyInformation(), TypeOfProcessing.JENA, ReasonerType.ELK, inferenceTypes);
				
		// STEP 3: save as XML
		System.out.println(SaveAsXML.obj2string(oquareMetrics));
		
	}
	
	@Test
	public void test_obo_Owlapi() throws UnsupportedEncodingException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		// STEP 1: obtain the ontology path
		File ontology = ResourceInJarAsFile.getResource(OBO_ONTOLOGY_PATH);
		
		// STEP 2: calculate OQuare metrics
		fakeOdvi.getOntologyInformation().setLocalPath(ontology.getPath());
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
		Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(fakeOdvi.getOntologyInformation(), TypeOfProcessing.OWLAPI, ReasonerType.ELK, inferenceTypes);
		
		// STEP 3: save as XML
		System.out.println(SaveAsXML.obj2string(oquareMetrics));
		
	}
	
	@Test
	public void test_obo_Jena() {
		
		try{
			// STEP 1: obtain the ontology path
			File ontology = ResourceInJarAsFile.getResource(OBO_ONTOLOGY_PATH);
		
			// STEP 2: calculate OQuare metrics
			fakeOdvi.getOntologyInformation().setLocalPath(ontology.getPath());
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
			CalculateOquareMetrics.getOquareMetrics(fakeOdvi.getOntologyInformation(), TypeOfProcessing.JENA, ReasonerType.ELK, inferenceTypes);
		}
		catch ( Exception ex ) {
			if ( ! ( ex.getMessage().toLowerCase().contains("content is not allowed in prolog."))) {
				assertTrue(false);
			}
		}
		
	}
	
	@Test
	public void test_EDAM_Owlapi() throws UnsupportedEncodingException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		// STEP 1: obtain the ontology path
		File ontology = new File("/Users/Garibaldie/Downloads/EDAM_1.7.owl");
		
		// STEP 2: calculate OQuare metrics
		fakeOdvi.getOntologyInformation().setLocalPath(ontology.getPath());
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
		Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(fakeOdvi.getOntologyInformation(), TypeOfProcessing.OWLAPI, ReasonerType.ELK, inferenceTypes);
		
		// STEP 3: save as XML
		System.out.println(SaveAsXML.obj2string(oquareMetrics));
		
	}
	
	@Test
	public void test_Zebra_Owlapi () throws UnsupportedEncodingException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		// STEP 1: obtain the ontology path
		File ontology = ResourceInJarAsFile.getResource(ZEBRA_FISH);
		
		// STEP 2: calculate OQuare metrics
		fakeOdvi.getOntologyInformation().setLocalPath(ontology.getPath());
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
		Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(fakeOdvi.getOntologyInformation(), TypeOfProcessing.OWLAPI, ReasonerType.ELK, inferenceTypes);
				
		// STEP 3: save as XML
		System.out.println(SaveAsXML.obj2string(oquareMetrics));
		
	}
	
	

	
}
