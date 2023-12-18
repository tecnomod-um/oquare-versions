package um.oquare.versions;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

public class Test_BubastisPreprocessedFile2BubastisDiffSummary {

	public static File preprocessedFolder;
	
	@BeforeClass
	public static void oneTimeSetUp () throws IOException, SecurityException, IllegalArgumentException, JAXBException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		Test_DownloadedInfoFile2BubastisPreprocessedFiles.oneTimeSetUp();
		Test_DownloadedInfoFile2BubastisPreprocessedFiles obj = new Test_DownloadedInfoFile2BubastisPreprocessedFiles();
		preprocessedFolder = obj.test_Single_Corpus1();
	}
	
	@Test
	public void test_Single_Corpus1() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		
		// STEP 1: save the file as an Excel
		String[] bubastisPreprocessedFiles = preprocessedFolder.list();
		for ( String bubastisPreprocessedFile : bubastisPreprocessedFiles ) {
			File currentFile = new File(preprocessedFolder+File.separator+bubastisPreprocessedFile);
			System.out.println(preprocessedFolder.getPath());
			System.out.println(currentFile);
			// STEP 1.1: calculate the diff
			BubastisPreprocessedFile2BubastisDiffSummary.calculateDiffs(currentFile);			
		}

		// STEP 2: save the file as an Excel
		String[] files = preprocessedFolder.list();
		for ( String file : files ) {
			System.out.println(file);
		}
		
	}
	
}
