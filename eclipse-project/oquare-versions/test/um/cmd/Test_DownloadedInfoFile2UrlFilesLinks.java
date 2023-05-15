package um.cmd;

import java.io.File;
import java.io.IOException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

public class Test_DownloadedInfoFile2UrlFilesLinks {


	@BeforeClass
	public static void setUp () throws IOException {
		um.oquare.versions.Test_DownloadedInfoFile2UrlFilesLinks.setUp();
	}
	
	@Test
	public void test_NoReplacement() throws IOException, JAXBException {

		// STEP 1: define the parameters
		String param = "--downloadedInfoFile "
				+ um.oquare.versions.Test_DownloadedInfoFile2UrlFilesLinks.downloadInformation.getAbsolutePath() + "";

		// STEP 2: execute the routine
		File f = DownloadedInfoFile2UrlFilesLinks.run(param.split(" "));

		// STEP 3: check the file
		um.oquare.versions.Test_DownloadedInfoFile2UrlFilesLinks.checkOutput_NoReplacement(f
				.getAbsolutePath());

	}

	@Test
	public void test_Replacement() throws IOException, JAXBException {

		// STEP 0: obtain the directory where we have the test files
		
		
		// STEP 1: define the parameters
		String param = "--downloadedInfoFile "
				+ um.oquare.versions.Test_DownloadedInfoFile2UrlFilesLinks.downloadInformation
						.getAbsolutePath() + " --replaceFilePath true "
				+ "--orgString "
				+ um.oquare.versions.Test_DownloadedInfoFile2UrlFilesLinks.orgString
				+ " --rpcString "
				+ um.oquare.versions.Test_DownloadedInfoFile2UrlFilesLinks.rpcString;

		// STEP 2: execute the routine
		File f = DownloadedInfoFile2UrlFilesLinks.run(param.split(" "));

		// STEP 3: check the file
		um.oquare.versions.Test_DownloadedInfoFile2UrlFilesLinks.checkOutput_Replacement(
				f.getAbsolutePath(),
				um.oquare.versions.Test_DownloadedInfoFile2UrlFilesLinks.rpcString);

	}

}
