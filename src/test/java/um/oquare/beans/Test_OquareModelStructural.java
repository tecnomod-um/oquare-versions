package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareModelStructural;
import um.library.xml.LoadFromXML;

public class Test_OquareModelStructural {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		xmlValue = "";
		xmlValue += "<oquareModelStructural structural=\"4.0\">"+"\n";
		xmlValue += "  <cohesion>3.0</cohesion>"+"\n";
		xmlValue += "  <consistency>5.0</consistency>"+"\n";
		xmlValue += "  <formalRelationSupport>1.0</formalRelationSupport>"+"\n";
		xmlValue += "  <formalisation>5.0</formalisation>"+"\n";
		xmlValue += "  <redundancy>5.0</redundancy>"+"\n";
		xmlValue += "  <tagledness>5.0</tagledness>"+"\n";
		xmlValue += "</oquareModelStructural>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareModelStructural value = (OquareModelStructural) LoadFromXML.string2obj(OquareModelStructural.class, xmlValue);
		assertNotNull(value);
	}

}
