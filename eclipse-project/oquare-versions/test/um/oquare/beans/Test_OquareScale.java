package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.astrid.Scale;
import um.library.xml.LoadFromXML;

public class Test_OquareScale {


	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws UnsupportedEncodingException, JAXBException {
		xmlValue = "";
		xmlValue += "<oquareScale>";
		xmlValue += "    <interval1>";
		xmlValue += "        <leftEndpoint>0.0</leftEndpoint>";
		xmlValue += "        <leftEndpointState>OPEN</leftEndpointState>";
		xmlValue += "        <rightEndpoint>1.0</rightEndpoint>";
		xmlValue += "        <rightEndpointState>OPEN</rightEndpointState>";
		xmlValue += "    </interval1>";
		xmlValue += "    <interval2>";
		xmlValue += "        <leftEndpoint>1.0</leftEndpoint>";
		xmlValue += "        <leftEndpointState>CLOSE</leftEndpointState>";
		xmlValue += "        <rightEndpoint>2.0</rightEndpoint>";
		xmlValue += "        <rightEndpointState>OPEN</rightEndpointState>";
		xmlValue += "    </interval2>";
		xmlValue += "    <interval3>";
		xmlValue += "        <leftEndpoint>2.0</leftEndpoint>";
		xmlValue += "        <leftEndpointState>CLOSE</leftEndpointState>";
		xmlValue += "        <rightEndpoint>3.0</rightEndpoint>";
		xmlValue += "        <rightEndpointState>OPEN</rightEndpointState>";
		xmlValue += "    </interval3>";
		xmlValue += "    <interval4>";
		xmlValue += "        <leftEndpoint>3.0</leftEndpoint>";
	    xmlValue += "        <leftEndpointState>CLOSE</leftEndpointState>";
		xmlValue += "        <rightEndpoint>4.0</rightEndpoint>";
		xmlValue += "        <rightEndpointState>OPEN</rightEndpointState>";
		xmlValue += "    </interval4>";
		xmlValue += "    <interval5>";
		xmlValue += "        <leftEndpoint>4.0</leftEndpoint>";
		xmlValue += "        <leftEndpointState>CLOSE</leftEndpointState>";
		xmlValue += "        <rightEndpoint>5.0</rightEndpoint>";
		xmlValue += "        <rightEndpointState>OPEN</rightEndpointState>";
		xmlValue += "    </interval5>";
		xmlValue += "</oquareScale>";
		
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		Scale value = (Scale) LoadFromXML.string2obj(Scale.class, xmlValue);
		assertNotNull(value);
	}


}
