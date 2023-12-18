package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareModelReliability;
import um.library.xml.LoadFromXML;

public class Test_OquareModelReliability {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		xmlValue = "";
		xmlValue += "<oquareModelReliability>"+"\n";
		xmlValue += "  <availability>3.0</availability>"+"\n";
		xmlValue += "  <recoverability>2.25</recoverability>"+"\n";
		xmlValue += "</oquareModelReliability>"+"\n";
		
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareModelReliability value = (OquareModelReliability) LoadFromXML.string2obj(OquareModelReliability.class, xmlValue);
		assertNotNull(value);
	}

}
