package um.oquare.beans;

import org.junit.BeforeClass;

public class Test_OquareMetricsScaled {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		
		xmlValue = "";
		xmlValue += "<oquareMetricsScaled>"+"\n";
		xmlValue += "  <ANOnto>1.0</ANOnto>"+"\n";
		xmlValue += "  <AROnto>1.0</AROnto>"+"\n";
		xmlValue += "  <CBOOnto>1.0</CBOOnto>"+"\n";
		xmlValue += "  <CROnto>1.0</CROnto>"+"\n";
		xmlValue += "  <DITOnto>5.0</DITOnto>"+"\n";
		xmlValue += "  <INROnto>1.0</INROnto>"+"\n";
		xmlValue += "  <LCOMOnto>5.0</LCOMOnto>"+"\n";
		xmlValue += "  <NACOnto>1.0</NACOnto>"+"\n";
		xmlValue += "  <NOCOnto>1.0</NOCOnto>"+"\n";
		xmlValue += "  <NOMOnto>1.0</NOMOnto>"+"\n";
		xmlValue += "  <RFCOnto>1.0</RFCOnto>"+"\n";
		xmlValue += "  <RROnto>2.0</RROnto>"+"\n";
		xmlValue += "  <TMOnto>1.0</TMOnto>"+"\n";
		xmlValue += "  <WMCOnto>1.0</WMCOnto>"+"\n";
		xmlValue += "</oquareMetricsScaled>"+"\n";
	}
	
	/*@Test
	public void test() throws JAXBException, UnsupportedEncodingException {
		// STEP 1: Load the XML
		OquareMetrics value = (OquareMetrics) LoadFromXML.string2obj(OquareMetrics.class, xmlValue);
		assertNotNull(value);
	}*/

}
