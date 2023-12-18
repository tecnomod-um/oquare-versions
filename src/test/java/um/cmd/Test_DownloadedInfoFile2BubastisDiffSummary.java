package um.cmd;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.BubastisReport;
import um.library.xml.LoadFromXML;

public class Test_DownloadedInfoFile2BubastisDiffSummary {

	@BeforeClass
	public static void oneTimeSetUp () throws IOException {
		um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.oneTimeSetUp();
	}
	
	@Test
	public void test() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		// STEP 1: define the parameters
		String param = "--downloadedInfoFile " + um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.corpus1_downloadInformation.getAbsolutePath();

		// STEP 2: execute the routine
		File bubastisReport = BubastisPreprocessedFile2BubastisDiffSummary.run(param.split(" "));

		// STEP 3: check the file
		assertTrue(bubastisReport.exists());
		System.out.println("Bubastis report save in: "+bubastisReport.getAbsolutePath());
		
		// STEP 4: load the resport
		BubastisReport bubReport = (BubastisReport) LoadFromXML.file2obj(BubastisReport.class, bubastisReport);
		assertNotNull(bubReport);
		
	}
}
