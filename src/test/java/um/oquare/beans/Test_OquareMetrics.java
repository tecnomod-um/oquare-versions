package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareMetrics;
import um.library.xml.LoadFromXML;

public class Test_OquareMetrics {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		
		xmlValue = "";
		xmlValue += "<oquareMetrics>"+"\n";
		xmlValue += "  <ANOnto>1.0</ANOnto>"+"\n";
		xmlValue += "  <AROnto>0.0</AROnto>"+"\n";
		xmlValue += "  <CBOOnto>1.003875968992248</CBOOnto>"+"\n";
		xmlValue += "  <CBOnto2>-1</CBOnto2>"+"\n";
		xmlValue += "  <CROnto>0.003861003861003861</CROnto>"+"\n";
		xmlValue += "  <DITOnto>8.0</DITOnto>"+"\n";
		xmlValue += "  <INROnto>1.803088803088803</INROnto>"+"\n";
		xmlValue += "  <LCOMOnto>5.244019138755981</LCOMOnto>"+"\n";
		xmlValue += "  <NACOnto>1.0</NACOnto>"+"\n";
		xmlValue += "  <NOCOnto>1.810077519379845</NOCOnto>"+"\n";
		xmlValue += "  <NOMOnto>0.003861003861003861</NOMOnto>"+"\n";
		xmlValue += "  <RFCOnto>1.0077519379844961</RFCOnto>"+"\n";
		xmlValue += "  <PROnto>-1</PROnto>"+"\n";
		xmlValue += "  <TMOnto>1.803088803088803</TMOnto>"+"\n";
		xmlValue += "  <TMOnto2>-1</TMOnto2>"+"\n";
		xmlValue += "  <POnto>-1</POnto>"+"\n";
		xmlValue += "  <RROnto>0.002136752136752137</RROnto>"+"\n";		
		xmlValue += "  <WMCOnto>1.806949806949807</WMCOnto>"+"\n";
		xmlValue += "  <WMCOnto2>-1</WMCOnto2>"+"\n";
		xmlValue += "</oquareMetrics>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {
		// STEP 1: Load the XML
		OquareMetrics value = (OquareMetrics) LoadFromXML.string2obj(OquareMetrics.class, xmlValue);
		assertNotNull(value);
	}

}
