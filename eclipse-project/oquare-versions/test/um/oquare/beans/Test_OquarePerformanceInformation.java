package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquarePerformanceInformation;
import um.library.xml.LoadFromXML;

public class Test_OquarePerformanceInformation {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		xmlValue = "";
		xmlValue += "<oquarePerformanceInformation>"+"\n";
		xmlValue += "  <processingType></processingType>"+"\n";
		xmlValue += "  <jvmMaxMem>4000000</jvmMaxMem>"+"\n";
		xmlValue += "  <oquareExecutionTime>100</oquareExecutionTime>"+"\n";
		xmlValue += "  <classesInSignature>100</classesInSignature>"+"\n";
		xmlValue += "  <leafClassesInSignature>100</leafClassesInSignature>"+"\n";
		xmlValue += "  <classificationTime>145323</classificationTime>"+"\n";
		xmlValue += "  <neo4GraphBuiltTime>152324</neo4GraphBuiltTime>"+"\n";
		xmlValue += "  <pathSearchTime>522324</pathSearchTime>"+"\n";
		xmlValue += "</oquarePerformanceInformation>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {
		// STEP 1: Load the XML
		OquarePerformanceInformation value = (OquarePerformanceInformation) LoadFromXML.string2obj(OquarePerformanceInformation.class, xmlValue);
		assertNotNull(value);
	}

}
