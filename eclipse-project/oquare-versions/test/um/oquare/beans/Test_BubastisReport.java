package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.BubastisReport;
import um.library.xml.LoadFromXML;

public class Test_BubastisReport {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws UnsupportedEncodingException, JAXBException {
		
		xmlValue = "";
		xmlValue += "<bubastisReport>"+"\n";
		xmlValue += "<report2ontologies>"+"\n";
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
		xmlValue += "</report2ontologies>"+"\n";
		xmlValue += "</bubastisReport>"+"\n";
		
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {
		// STEP 1: Load the XML
		BubastisReport value = (BubastisReport) LoadFromXML.string2obj(BubastisReport.class, xmlValue);
		assertNotNull(value.getReports().size() == 1);
		assertNotNull(value);
	}

}
