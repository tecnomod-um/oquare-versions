package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareScaleConfiguration;
import um.library.xml.LoadFromXML;

public class Test_OquareScaleConfiguration {


	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {		
		xmlValue = "";
		xmlValue += "<oquareScaleConfiguration>"+"\n";
		xmlValue += "    <scaleMapByMetrics>"+"\n";
		xmlValue += "        <entry>"+"\n";
		xmlValue += "            <key>RROnto</key>"+"\n";
		xmlValue += "            <value>"+"\n";
		xmlValue += "                <interval1>"+"\n";
		xmlValue += "                    <leftEndpoint>0.0</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>CLOSED</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.2</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>CLOSED</rightEndpointState>"+"\n";
		xmlValue += "                </interval1>"+"\n";
		xmlValue += "                <interval2>"+"\n";
		xmlValue += "                    <leftEndpoint>0.2</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.4</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>CLOSED</rightEndpointState>"+"\n";
		xmlValue += "                </interval2>"+"\n";
		xmlValue += "                <interval3>"+"\n";
		xmlValue += "                    <leftEndpoint>0.4</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.6</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>CLOSED</rightEndpointState>"+"\n";
		xmlValue += "                </interval3>"+"\n";
		xmlValue += "                <interval4>"+"\n";
		xmlValue += "                    <leftEndpoint>0.6</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.8</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>CLOSED</rightEndpointState>"+"\n";
		xmlValue += "                </interval4>"+"\n";
		xmlValue += "                <interval5>"+"\n";
		xmlValue += "                    <leftEndpoint>0.8</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.0</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>INFINITE</rightEndpointState>"+"\n";
		xmlValue += "                </interval5>"+"\n";
		xmlValue += "            </value>"+"\n";
		xmlValue += "        </entry>"+"\n";
		xmlValue += "        <entry>"+"\n";
		xmlValue += "            <key>CROnto</key>"+"\n";
		xmlValue += "            <value>"+"\n";
		xmlValue += "                <interval1>"+"\n";
		xmlValue += "                    <leftEndpoint>0.0</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>CLOSED</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.2</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>CLOSED</rightEndpointState>"+"\n";
		xmlValue += "                </interval1>"+"\n";
		xmlValue += "                <interval2>"+"\n";
		xmlValue += "                    <leftEndpoint>0.2</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.4</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>CLOSED</rightEndpointState>"+"\n";
		xmlValue += "                </interval2>"+"\n";
		xmlValue += "                <interval3>"+"\n";
		xmlValue += "                    <leftEndpoint>0.4</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.6</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>CLOSED</rightEndpointState>"+"\n";
		xmlValue += "                </interval3>"+"\n";
		xmlValue += "                <interval4>"+"\n";
		xmlValue += "                    <leftEndpoint>0.6</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.8</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>CLOSED</rightEndpointState>"+"\n";
		xmlValue += "                </interval4>"+"\n";
		xmlValue += "                <interval5>"+"\n";
		xmlValue += "                    <leftEndpoint>0.8</leftEndpoint>"+"\n";
		xmlValue += "                    <leftEndpointState>OPEN</leftEndpointState>"+"\n";
		xmlValue += "                    <rightEndpoint>0.0</rightEndpoint>"+"\n";
		xmlValue += "                    <rightEndpointState>INFINITE</rightEndpointState>"+"\n";
		xmlValue += "                </interval5>"+"\n";
		xmlValue += "            </value>"+"\n";
		xmlValue += "        </entry>"+"\n";
		xmlValue += "    </scaleMapByMetrics>"+"\n";
		xmlValue += "</oquareScaleConfiguration>"+"\n";
		
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareScaleConfiguration value = (OquareScaleConfiguration) LoadFromXML.string2obj(OquareScaleConfiguration.class, xmlValue);
		assertNotNull(value);
	}


}
