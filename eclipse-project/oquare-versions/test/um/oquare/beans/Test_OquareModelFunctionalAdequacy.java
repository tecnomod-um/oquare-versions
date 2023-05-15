package um.oquare.beans;

import static org.junit.Assert.assertNotNull;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.OquareModelFunctionalAdequacy;
import um.library.xml.LoadFromXML;

public class Test_OquareModelFunctionalAdequacy {

	public static String xmlValue = null;
	
	@BeforeClass
	public static void oneTimeSetUp () {
		xmlValue = "";
		xmlValue += "<oquareModelFunctionalAdequacy funtionalAdequacy=\"3.193055555555555\">"+"\n";
		xmlValue += "  <clusteringAndSimilarity>1.0</clusteringAndSimilarity>"+"\n";
		xmlValue += "  <consistentSearchAndQuery>3.4</consistentSearchAndQuery>"+"\n";
		xmlValue += "  <controlledVocabulary>5.0</controlledVocabulary>"+"\n";
		xmlValue += "  <guidanceAndDecisionTrees>3.0</guidanceAndDecisionTrees>"+"\n";
		xmlValue += "  <indexingAndLinking>2.3333333333333335</indexingAndLinking>"+"\n";
		xmlValue += "  <infering>5.0</infering>"+"\n";
		xmlValue += "  <knowledgeAcquisition>2.3333333333333335</knowledgeAcquisition>"+"\n";
		xmlValue += "  <knowledgeReuse>4.25</knowledgeReuse>"+"\n";
		xmlValue += "  <referenceOntology>3.0</referenceOntology>"+"\n";
		xmlValue += "  <resultsRepresentation>1.0</resultsRepresentation>"+"\n";
		xmlValue += "  <schemaAndValueReconciliation>3.0</schemaAndValueReconciliation>"+"\n";
		xmlValue += "  <textAnalysis>5.0</textAnalysis>"+"\n";
		xmlValue += "</oquareModelFunctionalAdequacy>"+"\n";
	}
	
	@Test
	public void test() throws JAXBException, UnsupportedEncodingException {		
		// STEP 1: Load the XML
		OquareModelFunctionalAdequacy value = (OquareModelFunctionalAdequacy) LoadFromXML.string2obj(OquareModelFunctionalAdequacy.class, xmlValue);
		assertNotNull(value);
	}

}
