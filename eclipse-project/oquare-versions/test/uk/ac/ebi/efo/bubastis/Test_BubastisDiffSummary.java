package uk.ac.ebi.efo.bubastis;

import static org.junit.Assert.assertTrue;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.BubastisDiffSummary;
import um.library.xml.SaveAsXML;

public class Test_BubastisDiffSummary {

	public static BubastisDiffSummary diffSummary;

	@BeforeClass
	public static void oneTime_setUp() {
		diffSummary = new BubastisDiffSummary();
		diffSummary.setNumberChangedClasses(4);
		diffSummary.setNumberNewClasses(0);
		diffSummary.setNumberDeletedClasses(0);
	}

	@Test
	public void test() throws UnsupportedEncodingException, JAXBException {
		System.out.println(SaveAsXML.obj2string(diffSummary));
		assertTrue(true);
	}

}
