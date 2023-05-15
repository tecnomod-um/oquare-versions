package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareModelTransferability;
import um.library.xml.LoadFromXML;

public class Test_OquareModelTransferability {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		xmlValue = "";
		xmlValue += "<oquareModelTransferability transferability=\"4.25\">"+"\n";
		xmlValue += "	<adaptability>4.25</adaptability>"+"\n";
		xmlValue += "</oquareModelTransferability>"+"\n";		
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareModelTransferability value = (OquareModelTransferability) LoadFromXML.string2obj(OquareModelTransferability.class, xmlValue);
		assertNotNull(value);
	}

}
