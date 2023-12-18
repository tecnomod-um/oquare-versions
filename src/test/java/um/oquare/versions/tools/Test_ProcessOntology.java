package um.oquare.versions.tools;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBException;





import org.apache.commons.io.FileUtils;
import org.junit.BeforeClass;
import org.junit.Test;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareGeneralInformation;
import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.oquare.beans.Test_OquareGeneralInformation;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

public class Test_ProcessOntology {

	private static OquareGeneralInformation fakeOdvi = null;
	
	private enum Type {
		OO, GO, GO_PLUS
	}
	
	private static final Type type = Type.GO_PLUS;
	
	@BeforeClass
	public static void oneTimeSetUp () throws JAXBException {
		Test_OquareGeneralInformation.oneTimeSetUp();
		fakeOdvi = (OquareGeneralInformation) LoadFromXML.string2obj(OquareGeneralInformation.class, Test_OquareGeneralInformation.xmlValue);
	}
	
	
	@Test
	public void test() throws IOException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		
		File ontology = null;
		URL url = null;
		switch (type) {
		case OO:
			System.out.println("OO");
			// STEP 1: obtain the ontology path
			url = new URL("http://miuras.inf.um.es/ontologies/oo.owl"); 
			ontology = File.createTempFile("file", "owl");
			FileUtils.copyURLToFile(url, ontology);
			break;
		case GO:
			System.out.println("GO");
			// STEP 1: obtain the ontology path
			url = new URL("http://purl.obolibrary.org/obo/go.owl"); 
			ontology = File.createTempFile("file", "owl");
			FileUtils.copyURLToFile(url, ontology);
			break;
		case GO_PLUS:
			System.out.println("GO_PLUS");
			url = new URL("http://purl.obolibrary.org/obo/go/extensions/go-plus.owl"); 
			ontology = File.createTempFile("file", "owl");
			FileUtils.copyURLToFile(url, ontology);
			break;
		default:
			break;
		}
		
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
		Oquare oquareMetrics = CalculateOquareMetrics.getOquareMetrics(
				fakeOdvi.getOntologyInformation(), 
				TypeOfProcessing.OWLAPI, 
				ReasonerType.ELK, 
				inferenceTypes);
				
		// STEP 3: save as XML
		System.out.println(SaveAsXML.obj2string(oquareMetrics));
		
	}


}
