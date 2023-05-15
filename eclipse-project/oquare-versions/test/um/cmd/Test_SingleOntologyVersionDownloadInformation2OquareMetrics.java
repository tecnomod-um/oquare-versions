package um.cmd;

import static org.junit.Assert.assertTrue;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.library.resources.ResourceInJarAsFile;
import um.library.xml.LoadFromXML;

public class Test_SingleOntologyVersionDownloadInformation2OquareMetrics {

	private static String ONTOLOGY_PATH = "./resources/pizza_consistent.owl";
	
	public static File ontology = null;
	public File extractOntoVerInfoFile = null;
	public File corpusDownloadInformationFile = null;
	
	@BeforeClass
    public static void oneTimeSetUp() throws IOException {
		ontology = ResourceInJarAsFile.getResource(ONTOLOGY_PATH);
    }
	
	@Before
	public void setUp() throws IOException {
		extractOntoVerInfoFile = create_ExtractOntoVerInfoFile(ontology);
		corpusDownloadInformationFile = create_CorpusDownloadInformationFile();
	}
	
	@Test
	public void test_Owlapi() throws Exception {	
		// STEP 1: build the parameters
		String parameters = "";
		parameters += "--corpusDownloadInformationFile ";
		parameters += corpusDownloadInformationFile.getAbsolutePath()+" ";
		parameters += "--extractOntoVerInfoFile ";
		parameters += extractOntoVerInfoFile.getAbsolutePath()+" ";
		parameters += " --typeOfProcessing OWLAPI";
		
		// STEP 3: run the routine
		SingleOntologyVersionDownloadInformation2OquareMetrics.main(parameters.split(" "));
		assertTrue(! extractOntoVerInfoFile.exists());
		
		// STEP 4: check the results
		CorpusDownloadInformation cdif = (CorpusDownloadInformation) LoadFromXML.file2obj(CorpusDownloadInformation.class, corpusDownloadInformationFile);
		assertTrue(cdif.getSuccessesful().size() == 1);
		System.out.println(cdif.getSuccessesful().get(0).getLocalPath());
		assertTrue(cdif.getError().size() == 0);
		
	}
	
	@Test
	public void test_Jena() throws Exception {
		
		// STEP 1: build the parameters
		String parameters = "";
		parameters += "--corpusDownloadInformationFile ";
		parameters += corpusDownloadInformationFile.getAbsolutePath()+" ";
		parameters += "--extractOntoVerInfoFile ";
		parameters += extractOntoVerInfoFile.getAbsolutePath()+" ";
		parameters += " --typeOfProcessing JENA";
		
		// STEP 3: run the routine
		SingleOntologyVersionDownloadInformation2OquareMetrics.main(parameters.split(" "));
		assertTrue(! extractOntoVerInfoFile.exists());
		
		// STEP 4: check the results
		CorpusDownloadInformation cdif = (CorpusDownloadInformation) LoadFromXML.file2obj(CorpusDownloadInformation.class, corpusDownloadInformationFile);
		assertTrue(cdif.getSuccessesful().size() == 1);
		System.out.println(cdif.getSuccessesful().get(0).getLocalPath());
		assertTrue(cdif.getError().size() == 0);
		
	}
	
	@Test
	public void test_Error() throws Exception {
		// STEP 1: create an error
		extractOntoVerInfoFile = create_ExtractOntoVerInfoFile(File.createTempFile("tmp", ".owl"));
		
		// STEP 1: build the parameters
		String parameters = "";
		parameters += "--corpusDownloadInformationFile ";
		parameters += corpusDownloadInformationFile.getAbsolutePath()+" ";
		parameters += "--extractOntoVerInfoFile ";
		parameters += extractOntoVerInfoFile.getAbsolutePath()+" ";
		parameters += " --typeOfProcessing JENA";
		
		// STEP 3: run the routine
		SingleOntologyVersionDownloadInformation2OquareMetrics.main(parameters.split(" "));
		assertTrue(extractOntoVerInfoFile.exists());
		
		// STEP 4: check the results
		CorpusDownloadInformation cdif = (CorpusDownloadInformation) LoadFromXML.file2obj(CorpusDownloadInformation.class, corpusDownloadInformationFile);
		assertTrue(cdif.getSuccessesful().size() == 0);
		assertTrue(cdif.getError().size() == 1);
		
		// STEP 5: repeate step 3
		SingleOntologyVersionDownloadInformation2OquareMetrics.main(parameters.split(" "));
		assertTrue(extractOntoVerInfoFile.exists());
		
		// STEP 6: repeate step 4
		cdif = (CorpusDownloadInformation) LoadFromXML.file2obj(CorpusDownloadInformation.class, corpusDownloadInformationFile);
		assertTrue(cdif.getSuccessesful().size() == 0);
		assertTrue(cdif.getError().size() == 1);
		
	}
	
	
	// AUXILIARY METHODS
	
	private static File create_CorpusDownloadInformationFile () throws IOException {
		String content = "";
		content += "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"+"\n";
		content += "<corpusDownloadInformation>"+"\n";
		content += "</corpusDownloadInformation>"+"\n";
		
		// Create a tmp file
		File file = File.createTempFile("corpusDownloadInformationFile", ".xml");
		file.delete();
		
		// Write in the file
		FileWriter fw = new FileWriter(file.getAbsoluteFile());
		BufferedWriter bw = new BufferedWriter(fw);
		bw.write(content);
		bw.close();
		
		return file;
	}

	private static File create_ExtractOntoVerInfoFile (File ontology) throws IOException {
		String content = "";
		content += "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>"+"\n";
		content += "<ontologyVersionDownloadInformation>"+"\n";
		content += "    <localPath>"+ontology.getAbsolutePath()+"</localPath>"+"\n";
		content += "    <ontologyVersion xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:type=\"ontologyVersionSourceforge\" idGlobal=\"1\" idVersion=\"1.1\">"+"\n";
		content += "        <commiter>girlwithglasses</commiter>"+"\n";
		content += "        <date>2005-08-19T09:11:16+02:00</date>"+"\n";
		content += "        <format>obo</format>"+"\n";
		content += "        <name>Biological Imaging Methods</name>"+"\n";
		content += "        <url>http://obo.cvs.sourceforge.net//viewvc/obo/obo/ontology/experimental_conditions/imaging_methods/image.obo?revision=1.1</url>"+"\n";
		content += "    </ontologyVersion>"+"\n";
		content += "</ontologyVersionDownloadInformation>"+"\n";
		
		// Create a tmp file
		File file = File.createTempFile("extractOntologyVerInfoFile", ".xml");
		file.delete();
		
		// Write in the file
		FileWriter fw = new FileWriter(file.getAbsoluteFile());
		BufferedWriter bw = new BufferedWriter(fw);
		bw.write(content);
		bw.close();
		
		return file;
	}	
	
}
