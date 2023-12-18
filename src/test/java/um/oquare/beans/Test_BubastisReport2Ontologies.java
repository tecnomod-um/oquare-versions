package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.BubastisReport2Ontologies;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;

public class Test_BubastisReport2Ontologies {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws JAXBException, UnsupportedEncodingException {
				
		xmlValue = "";
		xmlValue += "<bubastisReport2Ontologies>"+"\n";
		xmlValue += "<ontology1>"+"\n";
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
		xmlValue += "</ontology1>"+"\n";
		xmlValue += "<ontology2>"+"\n";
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
		xmlValue += "</ontology2>"+"\n";
		xmlValue += "<bubastisDiffSummary>"+"\n";
		xmlValue += "  <numberChangedClasses>1</numberChangedClasses>"+"\n";
		xmlValue += "  <numberNewClasses>1</numberNewClasses>"+"\n";
		xmlValue += "  <numberDeletedClasses>1</numberDeletedClasses>"+"\n";
		xmlValue += "</bubastisDiffSummary>"+"\n";
		xmlValue += "</bubastisReport2Ontologies>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {
				
		// STEP 1: Load the XML
		BubastisReport2Ontologies value = (BubastisReport2Ontologies) LoadFromXML.string2obj(BubastisReport2Ontologies.class, xmlValue);
		assertNotNull(value.getOntology1());
		assertNotNull(value.getOntology2());
		assertNotNull(value.getBubastisDiffSummary());
		assertNotNull(value);
		
		// STEP 2: Save the XML
		System.out.println(SaveAsXML.obj2string(value));
		
	}

}
