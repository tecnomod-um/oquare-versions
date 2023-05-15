package um.cmd;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBException;
import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.BubastisReport;
import um.library.xml.LoadFromXML;
import um.oquare.versions.Test_DownloadedInfoFile2BubastisPreprocessedFiles;

public class Test_BubastisPreprocessedFolder2BubastisReport {

	public static File preprocessedFolder;
	
	@BeforeClass
	public static void oneTimeSetUp () throws IOException, SecurityException, IllegalArgumentException, JAXBException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		um.oquare.versions.Test_BubastisPreprocessedFile2BubastisDiffSummary.oneTimeSetUp();
		Test_DownloadedInfoFile2BubastisPreprocessedFiles obj = new Test_DownloadedInfoFile2BubastisPreprocessedFiles();
		preprocessedFolder = obj.test_Single_Corpus1();
	}
	
	@Test
	public void test() throws SecurityException, IllegalArgumentException, IOException, JAXBException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		
		// STEP 1: define the parameters
		String param = "--bubastisPreprocessedFolder " + preprocessedFolder.getPath();

		// STEP 2: execute the routine
		File bubastisReport = BubastisPreprocessedFolder2BubastisReport.run(param.split(" "));

		// STEP 3: check the file
		assertTrue(bubastisReport.exists());
		System.out.println("Bubastis report 2 ontologies summary saved in: "+bubastisReport.getAbsolutePath());
		assertTrue(! preprocessedFolder.exists());
		assertTrue(bubastisReport.exists());
				
		// STEP 4: load the resport
		BubastisReport bubReport = (BubastisReport) LoadFromXML.file2obj(BubastisReport.class, bubastisReport);
		assertNotNull(bubReport);
		
	}

}
