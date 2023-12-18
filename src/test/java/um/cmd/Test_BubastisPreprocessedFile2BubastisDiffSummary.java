package um.cmd;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.BubastisReport2Ontologies;
import um.library.xml.LoadFromXML;
import um.oquare.versions.Test_DownloadedInfoFile2BubastisPreprocessedFiles;

public class Test_BubastisPreprocessedFile2BubastisDiffSummary {

	public static File preprocessedFolder;
	
	@BeforeClass
	public static void oneTimeSetUp () throws IOException, SecurityException, IllegalArgumentException, JAXBException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		um.oquare.versions.Test_BubastisPreprocessedFile2BubastisDiffSummary.oneTimeSetUp();
		Test_DownloadedInfoFile2BubastisPreprocessedFiles obj = new Test_DownloadedInfoFile2BubastisPreprocessedFiles();
		preprocessedFolder = obj.test_Single_Corpus1();
	}
	
	@Test
	public void test() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		// STEP 1: save the file as an Excel
		String[] bubastisPreprocessedFiles = preprocessedFolder.list();
		for ( String bubastisPreprocessedFile : bubastisPreprocessedFiles ) {
			File currentFile = new File(preprocessedFolder+File.separator+bubastisPreprocessedFile);
			
			// STEP 1: define the parameters
			String param = "--bubastisPreprocessedFile " + currentFile.getPath();

			// STEP 2: execute the routine
			File bubastisReport = BubastisPreprocessedFile2BubastisDiffSummary.run(param.split(" "));

			// STEP 3: check the file
			assertTrue(bubastisReport.exists());
			System.out.println("Bubastis report 2 ontologies summary saved in: "+bubastisReport.getAbsolutePath());
		
			// STEP 4: load the resport
			BubastisReport2Ontologies bubReport = (BubastisReport2Ontologies) LoadFromXML.file2obj(BubastisReport2Ontologies.class, bubastisReport);
			assertNotNull(bubReport);
		}
		
	}
}
