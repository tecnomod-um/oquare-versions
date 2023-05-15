package uk.ac.ebi.efo.bubastis;

import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;

import javax.xml.bind.JAXBException;

import org.junit.Before;
import org.junit.Test;

import um.gwt.shared.oquare.model.BubastisDiffSummary;
import um.library.resources.ResourceInJarAsFile;
import um.oquare.versions.tools.BubastisRestWrapper;

public class Test_BubastisWrapper {

	public static final String PIZZA_ONTOLOGY_CONSISTENT = "resources/pizza_consistent.owl";
	public static final String PIZZA_ONTOLOGY_INCONSISTENT = "resources/pizza_inconsistent.owl";
	
	public static final Integer EXPECTED_NEW_CLASSES = 0;
	public static final Integer EXPECTED_DELETED_CLASSES = 0;
	public static final Integer EXPECTED_CHANGED_CLASSES = 4;
	
	private File pizzaConsistent = null;
	private File pizzaInconsistent = null;
	
	@Before
	public void oneTimeSetUp () {
		pizzaConsistent = ResourceInJarAsFile.getResource(PIZZA_ONTOLOGY_CONSISTENT);
		pizzaInconsistent = ResourceInJarAsFile.getResource(PIZZA_ONTOLOGY_INCONSISTENT);
	}
	
	@Test
	public void test() throws IOException, JAXBException {
		BubastisDiffSummary diffFile = BubastisRestWrapper.applyBubastis(pizzaConsistent, pizzaInconsistent);
		assertEquals(diffFile.getNumberNewClasses(), EXPECTED_NEW_CLASSES);
		assertEquals(diffFile.getNumberDeletedClasses(), EXPECTED_DELETED_CLASSES);
		assertEquals(diffFile.getNumberChangedClasses(), EXPECTED_CHANGED_CLASSES);
	}

}
