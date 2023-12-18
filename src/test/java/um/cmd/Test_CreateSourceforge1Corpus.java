package um.cmd;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

//import um.corpus.Corpus;
import um.library.resources.ResourceInJarAsFile;
import um.library.xml.LoadFromXML;

public class Test_CreateSourceforge1Corpus {

	public static final String  SOURCEFORGE1_CORPUS_INFO = "./resources/sourceforge1corpus_1ontology.xml";
	public static final Integer SOURCEFORGE1_CORPUS_NUMBER = 2;
	public static final String  SOURCEFORGE1_CORPUS1_NAME = "corpus_001_BiologicalImagingMethods.xml";
	public static final Integer SOURCEFORGE1_CORPUS1_EXPECTED_ONTOLOGIES = 1;
	public static final Integer SOURCEFORGE1_CORPUS1_EXPECTED_VERSIONS = 8;
	public static final String  SOURCEFORGE1_CORPUS2_NAME = "corpus_002_AscomycetePhenotype.xml";
	public static final Integer SOURCEFORGE1_CORPUS2_EXPECTED_ONTOLOGIES = 1;
	public static final Integer SOURCEFORGE1_CORPUS2_EXPECTED_VERSIONS = 23;
	
	@Test
	public void test() throws Exception {
		System.out.println("Clase deshabilitada");
		/*
		// STEP 1: obtain the corpus infor file from the resoucres.
		File corpusInfoFile = ResourceInJarAsFile.getResource(SOURCEFORGE1_CORPUS_INFO);
		
		// STEP 2: generate the output directory
		File outputDir = File.createTempFile("outputDir", "");
		if ( ( outputDir.exists() ) && ( ! outputDir.isDirectory() ) ) {
			outputDir.delete();
			outputDir.mkdir();
		}
		
		// STEP 2: compose the parameters
		String parameters = "";
		parameters += "--sourceforge1_corpus_info_file_path ";
		parameters += corpusInfoFile.getAbsolutePath()+" ";
		parameters += "--outputDirectory ";
		parameters += outputDir.getAbsolutePath();
		
		// STEP 3: execute the routine
		CreateCorpus.main(parameters.split(" "));
		
		// STEP 4.1: check that two corpus are downloaded
		String[] fileList = outputDir.list();
		Set<String> tmpList = new HashSet<String>();
		assertTrue(fileList.length == SOURCEFORGE1_CORPUS_NUMBER);
		for ( String currentFileName : fileList ) {
			if ( currentFileName.compareTo(SOURCEFORGE1_CORPUS1_NAME)==0 ) {
				assertTrue(tmpList.add(currentFileName));
			}
			else if ( currentFileName.compareTo(SOURCEFORGE1_CORPUS2_NAME)==0 ) {
				assertTrue(tmpList.add(currentFileName));
			}
			else {
				assertTrue(false);
			}
		}
		assertTrue(tmpList.size() == 2);

		// STEP 4.1: check the content of each corpus
		for ( String currentFileName : fileList ) {
			Corpus corpus = (Corpus) LoadFromXML.file2obj(Corpus.class, new File(outputDir.getAbsolutePath()+File.separator+currentFileName));
			if ( currentFileName.compareTo(SOURCEFORGE1_CORPUS1_NAME)==0 ) {
				assertTrue(corpus.getOntologies().size() == SOURCEFORGE1_CORPUS1_EXPECTED_ONTOLOGIES);
				System.out.println(corpus.getOntologies().get(0).getVersions().size());
				assertTrue(corpus.getOntologies().get(0).getVersions().size() == SOURCEFORGE1_CORPUS1_EXPECTED_VERSIONS);
			}
			else if ( currentFileName.compareTo(SOURCEFORGE1_CORPUS2_NAME)==0 ) {
				assertTrue(corpus.getOntologies().size() == SOURCEFORGE1_CORPUS2_EXPECTED_ONTOLOGIES);
				System.out.println(corpus.getOntologies().get(0).getVersions().size());
				assertTrue(corpus.getOntologies().get(0).getVersions().size() == SOURCEFORGE1_CORPUS2_EXPECTED_VERSIONS);
			}
			else {
				assertTrue(false);
			}
		}
		
		System.out.println(outputDir.getAbsolutePath());
		*/
		
	}

}
