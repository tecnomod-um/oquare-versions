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

import um.library.poi.Book;
import um.library.resources.ResourceInJarAsFile;

public class Test_DownloadedInfoFile2ExcelFile {

	public static String CORPUS1_OQUARE_RESULTS_1_PATH = "./resources/04CorpusOQuareMetrics/corpus_001_BiologicalImagingMethods.xml/1/1.1/oquareResults.xml";
	public static String CORPUS1_OQUARE_RESULTS_2_PATH = "./resources/04CorpusOQuareMetrics/corpus_001_BiologicalImagingMethods.xml/1/1.2/oquareResults.xml";
	public static File corpus1_oquareResults1 = null;
	public static File corpus1_oquareResults2 = null;
	public static File corpus1_downloadInformation = null;
	
	public static String CORPUS2_OQUARE_RESULTS_1_PATH = "./resources/04CorpusOQuareMetrics/corpus_002_AscomycetePhenotype.xml/2/1.1/oquareResults.xml";
	public static String CORPUS2_OQUARE_RESULTS_2_PATH = "./resources/04CorpusOQuareMetrics/corpus_002_AscomycetePhenotype.xml/2/1.2/oquareResults.xml";
	public static File corpus2_oquareResults1 = null;
	public static File corpus2_oquareResults2 = null;
	public static File corpus2_downloadInformation = null;
	
	@BeforeClass
	public static void oneTimeSetUp () throws IOException {

		//
		// CORPUS 1
		// 
		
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
		
		//
		// CORPUS 2
		//
		
		// Step 1: obtain the two ontologies
		corpus2_oquareResults1 = ResourceInJarAsFile.getResource(CORPUS2_OQUARE_RESULTS_1_PATH);
		corpus2_oquareResults2 = ResourceInJarAsFile.getResource(CORPUS2_OQUARE_RESULTS_2_PATH);
					
		// Step 2: build the downloadInfo.xml file
		String content2 = "";		
		content2 += "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"+"\n";
		content2 += "<corpusDownloadInformation>"+"\n";
		content2 += "<successesful>"+"\n";
		content2 += "<localPath>"+corpus2_oquareResults1.getAbsolutePath()+"</localPath>"+"\n";
		content2 += "<ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"2\" idVersion=\"1.1\">"+"\n";
		content2 += "    <commiter>mariacostanzo</commiter>"+"\n";
		content2 += "    <date>2009-03-02T17:04:17+01:00</date>"+"\n";
		content2 += "    <format>obo</format>"+"\n";
		content2 += "    <name>Ascomycete Phenotype</name>"+"\n";
		content2 += "    <url>http://obo.cvs.sourceforge.net//viewvc/obo/obo/ontology/phenotype/ascomycete_phenotype.obo?revision=1.1</url>"+"\n";
		content2 += "</ontologyVersion>"+"\n";
		content2 += "</successesful>"+"\n";
		content2 += "<successesful>"+"\n";
		content2 += "<localPath>"+corpus2_oquareResults2.getAbsolutePath()+"</localPath>"+"\n";
		content2 += "<ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"2\" idVersion=\"1.2\">"+"\n";
		content2 += "    <commiter>mariacostanzo</commiter>"+"\n";
		content2 += "    <date>2009-05-01T17:12:27+02:00</date>"+"\n";
		content2 += "     <format>obo</format>"+"\n";
		content2 += "    <name>Ascomycete Phenotype</name>"+"\n";
		content2 += "    <url>http://obo.cvs.sourceforge.net//viewvc/obo/obo/ontology/phenotype/ascomycete_phenotype.obo?revision=1.2</url>"+"\n";
		content2 += "</ontologyVersion>"+"\n";
		content2 += "</successesful>"+"\n";
		content2 += "</corpusDownloadInformation>"+"\n";
				
		// Write in the file
		corpus2_downloadInformation = File.createTempFile("downloadInfo", ".xml");
		FileWriter fw2 = new FileWriter(corpus2_downloadInformation.getAbsoluteFile());
		BufferedWriter bw2 = new BufferedWriter(fw2);
		bw2.write(content2);
		bw2.close();
		
	}
	
	@Test
	public void test_Single_Corpus1() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// STEP 1: create the excel book
		Book book = DownloadedInfoFile2ExcelFile.createBook(corpus1_downloadInformation);
		
		// STEP 2: save the file as an Excel
		File outputFile = File.createTempFile("OquareMetricsExcel1", ".xlsx");
		outputFile.delete();
		book.saveAsExcelFile(outputFile);
		
		// STEP 3: check that the files has been created
		System.out.println(outputFile.getAbsolutePath());
		assertTrue(outputFile.exists());
	}
	
	@Test
	public void test_Single_Corpus2() throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// STEP 1: create the excel book
		Book book = DownloadedInfoFile2ExcelFile.createBook(corpus2_downloadInformation);
		
		// STEP 2: save the file as an Excel
		File outputFile = File.createTempFile("OquareMetricsExcel2", ".xlsx");
		outputFile.delete();
		book.saveAsExcelFile(outputFile);
		
		// STEP 3: check that the files has been created
		System.out.println(outputFile.getAbsolutePath());
		assertTrue(outputFile.exists());
	}
	
	@Test
	public void test_Multiple_Corpus1AndCorpus2 () throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
				
		// STEP 1: create the excel books to merge
		Book book1 = DownloadedInfoFile2ExcelFile.createBook(corpus1_downloadInformation);
		assertTrue(book1.getMatrixList().size() == 9);
		Book book2 = DownloadedInfoFile2ExcelFile.createBook(corpus2_downloadInformation);
		assertTrue(book2.getMatrixList().size() == 9);
		
		// STEP 2: merge the books
		Book mergedBook = DownloadedInfoFile2ExcelFile.createGlobalBook(book1, book2);
		
		// STEP 3: save the merged book as an Excel
		File outputFile = File.createTempFile("OquareMetricsExcelMerged", ".xlsx");
		outputFile.delete();
		mergedBook.saveAsExcelFile(outputFile);
		
		// STEP 4: check that the files has been created
		System.out.println(outputFile.getAbsolutePath());
		assertTrue(outputFile.exists());
		
	}
	

}
