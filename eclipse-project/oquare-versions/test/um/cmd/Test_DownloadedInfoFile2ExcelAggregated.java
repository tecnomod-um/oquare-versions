package um.cmd;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

public class Test_DownloadedInfoFile2ExcelAggregated {


	@BeforeClass
	public static void oneTimeSetUp () throws IOException {
		um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.oneTimeSetUp();
	}
	
	@Test
	public void test() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		File outputFile = File.createTempFile("aggregatedExcel", ".xlsx");
		outputFile.delete();
		List<String> downloadedInfoFiles = new LinkedList<String>();
		downloadedInfoFiles.add(um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.corpus1_downloadInformation.getAbsolutePath());
		downloadedInfoFiles.add(um.oquare.versions.Test_DownloadedInfoFile2ExcelFile.corpus2_downloadInformation.getAbsolutePath());
		
		// STEP 1: define the parameters
		String param = "";
		param += "--downloadedInfoFiles ";
		for ( String downloadedInfoFile : downloadedInfoFiles ) {
			param += downloadedInfoFile;
			param += ",";
		}
		param = param.substring(0, param.length()-1);
		param += " ";
		param += "--outputFile "+outputFile.getAbsolutePath();

		System.out.println(param);
		// STEP 2: execute the routine
		File excelFile = DownloadedInfoFile2ExcelAggregated.run(param.split(" "));

		// STEP 3: check the file
		assertTrue(excelFile.exists());
		System.out.println("Aggregated excel created with:");
		for ( String downloadedInfoFile : downloadedInfoFiles ) {
			System.out.println("\t"+downloadedInfoFile);
		}
		System.out.println("Aggregated excel file save in: ");
		System.out.println("\t"+excelFile.getAbsolutePath());

	}
}
