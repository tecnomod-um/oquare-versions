package um.cmd;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBException;
import org.junit.BeforeClass;
import org.junit.Test;

public class Test_DownloadedInfoFile2BubastisPreprocessedFiles {

	@BeforeClass
	public static void oneTimeSetUp () throws IOException {
		um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.oneTimeSetUp();
	}
	
	@Test
	public void test() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		
		// STEP 1: define the parameters
		String param = "--downloadedInfoFile " + um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.corpus1_downloadInformation.getAbsolutePath();

		// STEP 2: execute the routine
		File outputFolder = DownloadedInfoFile2BubastisPreprocessedFiles.run(param.split(" "));

		// STEP 3: check the file
		assertTrue(outputFolder.exists());
		System.out.println("Bubastis preprocessed fildes saved in: "+outputFolder.getAbsolutePath());
		
		// STEP 4: show the preprocessed files
		String[] files = outputFolder.list();
		for ( String file : files ) {
			System.out.println(file);
		}
		assertTrue(files.length == 1);
		
	}
}
