package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareInterval;
import um.library.xml.LoadFromXML;

public class Test_OquareInterval {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws UnsupportedEncodingException, JAXBException {
		xmlValue = "";
		xmlValue += "<oquareInterval>"+"\n";
		xmlValue += "    <leftEndpoint>0.0</leftEndpoint>"+"\n";
		xmlValue += "    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "    <rightEndpoint>0.0</rightEndpoint>"+"\n";
		xmlValue += "    <rightEndpointState>OPEN</rightEndpointState>"+"\n";
		xmlValue += "</oquareInterval>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareInterval value = (OquareInterval) LoadFromXML.string2obj(OquareInterval.class, xmlValue);
		assertNotNull(value);
	}

}
