package um.cmd;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.oquare.model.BubastisReport;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.oquare.beans.Test_BubastisReport;

public class Test_DownloadedInfoFile2Excel {


	@BeforeClass
	public static void oneTimeSetUp () throws IOException {
		um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.oneTimeSetUp();
	}
	
	@Test
	public void test() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		// STEP 1: define the parameters
		String param = "--downloadedInfoFile " + um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.corpus1_downloadInformation.getAbsolutePath() + " --replaceFilePath false";

		// STEP 2: execute the routine
		File excelFile = DownloadedInfoFile2Excel.run(param.split(" "));

		// STEP 3: check the file
		assertTrue(excelFile.exists());
		System.out.println("Excel file save in: "+excelFile.getAbsolutePath());

	}
	
	@Test
	public void test_WithBubastisReport() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		// STEP 1: define the parameters
		String param = "--downloadedInfoFile " + um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.corpus1_downloadInformation.getAbsolutePath() + " --replaceFilePath false";

		// STEP 2: create a bubastis report
		Test_BubastisReport.oneTimeSetUp();
		File outputFile = new File(um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.corpus1_downloadInformation.getParent()+File.separator+BubastisPreprocessedFolder2BubastisReport.BUBASTIS_REPORT_FILE);
		BubastisReport bubReport = (BubastisReport) LoadFromXML.string2obj(BubastisReport.class, Test_BubastisReport.xmlValue);
		SaveAsXML.obj2file(bubReport, outputFile);
		
		// STEP 3: execute the routine
		File excelFile = DownloadedInfoFile2Excel.run(param.split(" "));

		// STEP 4: check the file
		assertTrue(excelFile.exists());
		System.out.println("Excel file save in: "+excelFile.getAbsolutePath());

	}
	
}
