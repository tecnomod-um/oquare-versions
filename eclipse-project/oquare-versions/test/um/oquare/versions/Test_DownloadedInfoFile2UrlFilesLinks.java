package um.oquare.versions;

import static org.junit.Assert.assertTrue;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.xml.bind.JAXBException;

import org.junit.BeforeClass;
import org.junit.Test;

import um.library.files.FilesManagement;
import um.library.resources.ResourceInJarAsFile;

public class Test_DownloadedInfoFile2UrlFilesLinks {

	public static String ONTOLOGY1_PATH = "./resources/pizza_consistent.owl";
	public static String ONTOLOGY2_PATH = "./resources/dendriticCell.7.1.1.owl";

	public static File ontology1 = null;
	public static File ontology2 = null;
	public static File downloadInformation = null;
	public static String orgString = null;
	public static String rpcString = null;
	
	@BeforeClass
	public static void setUp () throws IOException {
		
		// Step 1: obtain the two ontologies
		ontology1 = ResourceInJarAsFile.getResource(ONTOLOGY1_PATH);
		ontology2 = ResourceInJarAsFile.getResource(ONTOLOGY2_PATH);
				
		// Step 2: build the downloadInfo.xml file
		String content = "";
		content += "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"+"\n";
		content += "<corpusDownloadInformation>"+"\n";
		content += "<successesful>"+"\n";
		content += "    <localPath>"+ontology1.getAbsolutePath()+"</localPath>"+"\n";
		content += "    <ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"1\" idVersion=\"1.7\">"+"\n";
		content += "        <commiter>jmm13</commiter>"+"\n";
		content += "        <date>2011-05-24T17:40:41+02:00</date>"+"\n";
		content += "        <format>owl</format>"+"\n";
		content += "        <name>"+ontology1.getName()+"</name>"+"\n";
		content += "        <url>http://www.google.es</url>"+"\n";
		content += "    </ontologyVersion>"+"\n";
		content += "</successesful>"+"\n";
		content += "<successesful>"+"\n";
		content += "    <localPath>"+ontology2.getAbsolutePath()+"</localPath>"+"\n";
		content += "    <ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"1\" idVersion=\"1.7\">"+"\n";
		content += "        <commiter>jmm13</commiter>"+"\n";
		content += "        <date>2011-05-24T17:40:41+02:00</date>"+"\n";
		content += "        <format>owl</format>"+"\n";
		content += "        <name>"+ontology2.getName()+"</name>"+"\n";
		content += "        <url>http://www.google.es</url>"+"\n";
		content += "    </ontologyVersion>"+"\n";
		content += "</successesful>"+"\n";
		content += "</corpusDownloadInformation>"+"\n";
		
		// Write in the file
		downloadInformation = File.createTempFile("downloadInfo", ".xml");
		FileWriter fw = new FileWriter(downloadInformation.getAbsoluteFile());
		BufferedWriter bw = new BufferedWriter(fw);
		bw.write(content);
		bw.close();
		
		// Calcualte text to replace
		orgString = downloadInformation.getAbsolutePath().replace(downloadInformation.getName(), "");
		rpcString = "http://test.um.es/";
		
	}
	
	@Test
	public void test_NoReplacement() throws IOException, JAXBException {
		// STEP 1: create the converted file
		File f = DownloadedInfoFile2UrlFilesLinks.convert(downloadInformation, null, null);
		System.out.println(f.getAbsolutePath());
		
		// STEP 2: check the output
		checkOutput_NoReplacement(f.getAbsolutePath());
	}

	@Test
	public void test_Replacement() throws IOException, JAXBException {
		// STEP 1: create the converted file
		File f = DownloadedInfoFile2UrlFilesLinks.convert(downloadInformation, orgString, rpcString);
		System.out.println(f.getAbsolutePath());
		
		// STEP 2: check the output
		checkOutput_Replacement(f.getAbsolutePath(), rpcString);
	}

	public static Boolean checkOutput_NoReplacement(String inputFilePath)
			throws IOException {
		String[] lines = FilesManagement.loadStringArrayFromAFile(
				inputFilePath, '\n');
		Integer count = 0;
		for (String line : lines) {
			if (line.compareTo(ontology1.getAbsolutePath()) == 0) {
				count++;
			} else if (line.compareTo(ontology2.getAbsolutePath() ) == 0) {
				count++;
			} else {
				count--;
			}
		}
		assertTrue(count == 2);
		return true;
	}
	
	public static Boolean checkOutput_Replacement(String inputFilePath, String rpcString)
			throws IOException {
		String[] lines = FilesManagement.loadStringArrayFromAFile(
				inputFilePath, '\n');
		Integer count = 0;
		for (String line : lines) {
			if (line.compareTo(rpcString+ontology1.getName()) == 0) {
				count++;
			} else if (line.compareTo(rpcString+ontology2.getName()) == 0) {
				count++;
			} else {
				count--;
			}
		}
		assertTrue(count == 2);
		return true;
	}

}
