package um.cmd;

import java.io.File;

public class TestBusbastis {

	//private static final String CORPUS0 = "corpus_001_EDAMBioinformaticsOperations.xml";
	private static final String CORPUS1 = "corpus_CHEBI_ChemicalEntitiesOfBiologicalInterestOntology.xml";
	private static final String CORPUS2 = "corpus_GO_GeneOntology.xml";
	private static final String CORPUS3 = "corpus_OBI_OntologyForBiomedicalInvestigations.xml";
	private static final String CORPUS4 = "corpus_PATO_PhenotypicQualityOntology.xml";
	private static final String CORPUS5 = "corpus_PO_PlantOntology.xml";
	private static final String CORPUS6 = "corpus_PR_ProteinOntology.xml";
	private static final String CORPUS7 = "corpus_XAO_XenopusAnatomy.xml";
	private static final String CORPUS8 = "corpus_ZFA_ZebrafishAnatomy.xml";
	
	public static void main(String[] args) throws Exception {
		createExcel(CORPUS1);
		createExcel(CORPUS2);
		createExcel(CORPUS3);
		createExcel(CORPUS4);
		createExcel(CORPUS5);
		createExcel(CORPUS6);
		createExcel(CORPUS7);
		createExcel(CORPUS8);
	}

	public static void createExcel (String corpus) throws Exception {
		// STEP 1:
		String arg1 = "--downloadedInfoFile C:\\xampp\\htdocs\\oquare\\04CorpusOQuareMetrics\\"+corpus+"\\downloadInfo.xml";
		arg1 += " --replaceFilePath true ";
		arg1 += " --orgString C:\\xampp\\htdocs\\oquare ";
		arg1 += " --rpcString http://koke.no-ip.org:8088/oquare ";
				
		DownloadedInfoFile2Excel.main(arg1.split(" "));
		
	}
	
	public static void processCorpus (String corpus) throws Exception {
		
		// STEP 1:
		String arg1 = "--downloadedInfoFile C:\\xampp\\htdocs\\oquare\\04CorpusOQuareMetrics\\"+corpus+"\\downloadInfo.xml";
		DownloadedInfoFile2BubastisPreprocessedFiles.main(arg1.split(" "));
		
		// STEP 2: 
		File dir = new File("C:\\xampp\\htdocs\\oquare\\04CorpusOQuareMetrics\\"+corpus+"\\tmpBubastisPreprocessedFolder"); 
		for ( File bubastisPreprocessedFile : dir.listFiles() ) {
			String arg2 = "--bubastisPreprocessedFile "+bubastisPreprocessedFile.getPath();
			System.out.println(arg2);
			BubastisPreprocessedFile2BubastisDiffSummary.main(arg2.split(" "));
		}
		
		// STEP 3:
		String arg3 = "--bubastisPreprocessedFolder "+dir.getAbsolutePath();
		BubastisPreprocessedFolder2BubastisReport.run(arg3.split(" "));
		
		// STEP 4: 
		String arg4 = "--downloadedInfoFile C:\\xampp\\htdocs\\oquare\\04CorpusOQuareMetrics\\"+corpus+"\\downloadInfo.xml --replaceFilePath false";
		DownloadedInfoFile2Excel.run(arg4.split(" "));
	}
	
}
