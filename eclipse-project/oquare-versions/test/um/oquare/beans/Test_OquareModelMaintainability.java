package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareModelMaintainability;
import um.library.xml.LoadFromXML;

public class Test_OquareModelMaintainability {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		xmlValue = "";
		xmlValue += "<oquareModelMaintainability maintainability=\"4.342063492063493\">"+"\n";
		xmlValue += "  <analysability>4.166666666666667</analysability>"+"\n";
		xmlValue += "  <changeability>4.285714285714286</changeability>"+"\n";
		xmlValue += "  <modificationStability>4.6</modificationStability>"+"\n";
		xmlValue += "  <modularity>5.0</modularity>"+"\n";
		xmlValue += "  <reusability>3.8333333333333335</reusability>"+"\n";
		xmlValue += "  <testeability>4.166666666666667</testeability>"+"\n";
		xmlValue += "</oquareModelMaintainability>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareModelMaintainability value = (OquareModelMaintainability) LoadFromXML.string2obj(OquareModelMaintainability.class, xmlValue);
		assertNotNull(value);
	}

}
