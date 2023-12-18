package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareModelCompatibility;
import um.library.xml.LoadFromXML;

public class Test_OquareModelCompatibility {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		xmlValue = "";
		xmlValue += "<oquareModelCompatibility compatibility=\"4.25\">"+"\n";
		xmlValue += "  <replaceability>4.25</replaceability>"+"\n";
		xmlValue += "</oquareModelCompatibility>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareModelCompatibility value = (OquareModelCompatibility) LoadFromXML.string2obj(OquareModelCompatibility.class, xmlValue);
		assertNotNull(value);
	}

}
