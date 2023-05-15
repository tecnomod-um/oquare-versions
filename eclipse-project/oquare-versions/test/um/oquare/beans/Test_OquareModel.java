package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareModel;
import um.library.xml.LoadFromXML;

public class Test_OquareModel {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		
		xmlValue = "";
		xmlValue += "<oquareModel oquareValue=\"3.6718962585034016\">"+"\n";
		Test_OquareModelCompatibility.oneTimeSetUp();
		xmlValue += Test_OquareModelCompatibility.xmlValue;
		Test_OquareModelFunctionalAdequacy.oneTimeSetUp();
		xmlValue += Test_OquareModelFunctionalAdequacy.xmlValue;
		Test_OquareModelMaintainability.oneTimeSetUp();
		xmlValue += Test_OquareModelMaintainability.xmlValue;
		Test_OquareModelOperability.oneTimeSetUp();
		xmlValue += Test_OquareModelOperability.xmlValue;
		Test_OquareModelReliability.oneTimeSetUp();
		xmlValue += Test_OquareModelReliability.xmlValue;
		Test_OquareModelStructural.oneTimeSetUp();
		xmlValue += Test_OquareModelStructural.xmlValue;
		Test_OquareModelTransferability.oneTimeSetUp();
		xmlValue += Test_OquareModelTransferability.xmlValue;
		xmlValue += "</oquareModel>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {
		// STEP 1: Load the XML
		OquareModel value = (OquareModel) LoadFromXML.string2obj(OquareModel.class, xmlValue);
		assertNotNull(value);
	}

}
