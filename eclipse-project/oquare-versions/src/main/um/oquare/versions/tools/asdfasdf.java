package um.oquare.versions.tools;

import static org.junit.Assert.assertNotNull;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBException;

import org.apache.commons.io.FileUtils;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareGeneralInformation;
import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

public class asdfasdf {

	public static void main(String[] args) throws IOException, JAXBException, OWLOntologyCreationException, ReasonerException {
		
		String xmlValue = "";
		xmlValue += "<oquareGeneralInformation>"+"\n";
		xmlValue += "  <ontologyInformation>"+"\n";
		xmlValue += "    <localPath>../../corpus_001_BiologicalImagingMethods.xml/1/1.1/1.1.1.obo</localPath>"+"\n";
		xmlValue += "    <ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"1\" idVersion=\"1.1\">"+"\n";
		xmlValue += "      <commiter>girlwithglasses</commiter>"+"\n";
		xmlValue += "      <date>2005-08-19T09:11:16+02:00</date>"+"\n";
		xmlValue += "      <format>obo</format>"+"\n";
		xmlValue += "      <name>Biological Imaging Methods</name>"+"\n";
		xmlValue += "      <url>http://obo.cvs.sourceforge.net//viewvc/obo/obo/ontology/experimental_conditions/imaging_methods/image.obo?revision=1.1</url>"+"\n";
		xmlValue += "    </ontologyVersion>"+"\n";
		xmlValue += "  </ontologyInformation>"+"\n";
		xmlValue += "</oquareGeneralInformation>"+"\n";
		
		// STEP 1: Load the XML
		OquareGeneralInformation value = (OquareGeneralInformation) LoadFromXML.string2obj(OquareGeneralInformation.class, xmlValue);
		assertNotNull(value.getOntologyInformation());
		assertNotNull(value);
		
		// STEP 1: obtain the ontology path
		File tmpFile = File.createTempFile("asdf", ".owl");
		FileUtils.copyURLToFile(new URL("http://tinman.cs.gsu.edu/~mmcdaniel/converted/oquare/unitpato.xml"), tmpFile);
				
		// STEP 2: calculate OQuare metrics
		OquareGeneralInformation fakeOdvi = (OquareGeneralInformation) LoadFromXML.string2obj(OquareGeneralInformation.class, xmlValue);

		fakeOdvi.getOntologyInformation().setLocalPath(tmpFile.getPath());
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
	
}
