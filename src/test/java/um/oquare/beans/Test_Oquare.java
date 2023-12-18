package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.Oquare;
import um.library.xml.LoadFromXML;

public class Test_Oquare {

	public static String xmlValue_WithoutPerformance = null;
	public static String xmlValue_WithPerformance = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		String commonPart = "";
		Test_OquareGeneralInformation.oneTimeSetUp();
		commonPart += Test_OquareGeneralInformation.xmlValue;
		Test_OquareMetrics.oneTimeSetUp();
		commonPart += Test_OquareMetrics.xmlValue;
		Test_OquareMetricsScaled.oneTimeSetUp();
		commonPart += Test_OquareMetricsScaled.xmlValue;
		Test_OquareBasicMetrics.oneTimeSetUp();
		commonPart += Test_OquareBasicMetrics.xmlValue;
		Test_OquareModel.oneTimeSetUp();
		commonPart += Test_OquareModel.xmlValue;
		Test_OquareScaleConfiguration.oneTimeSetUp();
		commonPart += Test_OquareScaleConfiguration.xmlValue;
		System.out.println(commonPart);
		// Create XML without performance information
		xmlValue_WithoutPerformance = "";
		xmlValue_WithoutPerformance += "<oquare>"+"\n";
		xmlValue_WithoutPerformance+=commonPart;
		xmlValue_WithoutPerformance += "</oquare>"+"\n";
		// Create XML with performance information
		xmlValue_WithPerformance = "";
		xmlValue_WithPerformance += "<oquare>"+"\n";
		xmlValue_WithPerformance+=commonPart;
		Test_OquarePerformanceInformation.oneTimeSetUp();
		xmlValue_WithPerformance += Test_OquarePerformanceInformation.xmlValue;
		xmlValue_WithPerformance += "</oquare>"+"\n";	
		System.out.println(xmlValue_WithoutPerformance);
	}
	
	@Test
	public void test_WithoutPerformance() throws JAXBException, IOException {
		// STEP 1: Load the XML
		Oquare value = (Oquare) LoadFromXML.string2obj(Oquare.class, xmlValue_WithoutPerformance);
		checkCommonPart(value);
		assertNotNull(value);
	}
	
	@Test
	public void test_WithPerformance() throws JAXBException, IOException {
		// STEP 1: Load the XML
		Oquare value = (Oquare) LoadFromXML.string2obj(Oquare.class, xmlValue_WithPerformance);
		checkCommonPart(value);
		assertNotNull(value);
	}
	
	private void checkCommonPart (Oquare value) {
		assertNotNull(value.getOquareGeneralInformation());
		assertNotNull(value.getOquareMetrics());
		assertNotNull(value.getOquareBasicMetrics());
		assertNotNull(value.getOquareModel());
		assertNotNull(value.getOquareScaleConfiguration());
		assertNotNull(value.getOquareScaleConfiguration().getScaleMapByMetrics());
	}

}
