package um.oquare.versions;

import static org.junit.Assert.assertTrue;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBException;
import org.junit.BeforeClass;
import org.junit.Test;

import um.library.resources.ResourceInJarAsFile;

public class Test_DownloadedInfoFile2BubastisPreprocessedFiles {

	public static String CORPUS1_OQUARE_RESULTS_1_PATH = "./resources/04CorpusOQuareMetrics/corpus_001_BiologicalImagingMethods.xml/1/1.1/oquareResults.xml";
	public static String CORPUS1_OQUARE_RESULTS_2_PATH = "./resources/04CorpusOQuareMetrics/corpus_001_BiologicalImagingMethods.xml/1/1.2/oquareResults.xml";
	public static File corpus1_oquareResults1 = null;
	public static File corpus1_oquareResults2 = null;
	public static File corpus1_downloadInformation = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws IOException {
		
		// Step 1: obtain the two ontologies
		corpus1_oquareResults1 = ResourceInJarAsFile.getResource(CORPUS1_OQUARE_RESULTS_1_PATH);
		corpus1_oquareResults2 = ResourceInJarAsFile.getResource(CORPUS1_OQUARE_RESULTS_2_PATH);
				
		// Step 2: build the downloadInfo.xml file
		String content1 = "";		
		content1 += "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"+"\n";
		content1 += "<corpusDownloadInformation>"+"\n";
		content1 += "    <error>"+"\n";
		content1 += "        <localPath>The ontology file format could not been recognised.</localPath>"+"\n";
		content1 += "        <ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"1\" idVersion=\"1.3\">"+"\n";
		content1 += "            <commiter>jmm13</commiter>"+"\n";
		content1 += "            <date>2010-04-29T01:20:00+02:00</date>"+"\n";
		content1 += "            <format>obo</format>"+"\n";
		content1 += "            <name>Biological Imaging Methods</name>"+"\n";
		content1 += "            <url>http://obo.cvs.sourceforge.net//viewvc/obo/obo/ontology/experimental_conditions/imaging_methods/image.obo?revision=1.3</url>"+"\n";
		content1 += "        </ontologyVersion>"+"\n";
		content1 += "    </error>"+"\n";
		content1 += "    <successesful>"+"\n";
		content1 += "        <localPath>"+corpus1_oquareResults1.getAbsolutePath()+"</localPath>"+"\n";
		content1 += "        <ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"1\" idVersion=\"1.1\">"+"\n";
		content1 += "            <commiter>girlwithglasses</commiter>"+"\n";
		content1 += "            <date>2005-08-19T09:11:16+02:00</date>"+"\n";
		content1 += "            <format>obo</format>"+"\n";
		content1 += "            <name>Biological Imaging Methods</name>"+"\n";
		content1 += "            <url>http://obo.cvs.sourceforge.net//viewvc/obo/obo/ontology/experimental_conditions/imaging_methods/image.obo?revision=1.1</url>"+"\n";
		content1 += "        </ontologyVersion>"+"\n";
		content1 += "    </successesful>"+"\n";
		content1 += "    <successesful>"+"\n";
		content1 += "        <localPath>"+corpus1_oquareResults2.getAbsolutePath()+"</localPath>"+"\n";
		content1 += "        <ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"1\" idVersion=\"1.2\">"+"\n";
		content1 += "            <commiter>jmm13</commiter>"+"\n";
		content1 += "            <date>2010-03-18T16:02:54+01:00</date>"+"\n";
		content1 += "            <format>obo</format>"+"\n";
		content1 += "            <name>Biological Imaging Methods</name>"+"\n";
		content1 += "            <url>http://obo.cvs.sourceforge.net//viewvc/obo/obo/ontology/experimental_conditions/imaging_methods/image.obo?revision=1.2</url>"+"\n";
		content1 += "        </ontologyVersion>"+"\n";
		content1 += "    </successesful>"+"\n";
		content1 += "</corpusDownloadInformation>"+"\n";
		
		// Write in the file
		corpus1_downloadInformation = File.createTempFile("downloadInfo", ".xml");
		FileWriter fw1 = new FileWriter(corpus1_downloadInformation.getAbsoluteFile());
		BufferedWriter bw1 = new BufferedWriter(fw1);
		bw1.write(content1);
		bw1.close();
		
	}
	
	@Test
	public File test_Single_Corpus1() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		File outputFolder = File.createTempFile("outputFolder", "");
		outputFolder.delete();
		outputFolder.mkdir();
		
		// STEP 1: create the excel book
		Boolean result = DownloadedInfoFile2BubastisPreprocessedFiles.createFiles(corpus1_downloadInformation, outputFolder);
		assertTrue(result);
		
		// STEP 2: save the file as an Excel
		String[] files = outputFolder.list();
		for ( String file : files ) {
			System.out.println(file);
		}
		
		return outputFolder;
	
	}
	
}
