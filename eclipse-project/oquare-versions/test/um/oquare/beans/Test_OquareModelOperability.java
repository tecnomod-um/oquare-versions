package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareModelOperability;
import um.library.xml.LoadFromXML;

public class Test_OquareModelOperability {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		xmlValue = "";
		xmlValue += "<oquareModelOperability operability=\"4.0\">"+"\n";
		xmlValue += "  <lerneability>4.0</lerneability>"+"\n";
		xmlValue += "</oquareModelOperability>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareModelOperability value = (OquareModelOperability) LoadFromXML.string2obj(OquareModelOperability.class, xmlValue);
		assertNotNull(value);
	}

}
