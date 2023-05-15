package um.oquare.versions.corpus.info;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import um.library.xml.SaveAsXML;

public class Test_CorpusInfoList {

	private static String GLOBAL_ID = "1";
	private static String NAME = "test";
	private static String FORMAT = "OWL";
	private static String URL = "http:...";
	
	@Test
	public void test() throws UnsupportedEncodingException, JAXBException {
		
		// Create the corpus
		CorpusInfoList list = new CorpusInfoList();
		CorpusInfo sourceforge1 = new CorpusInfo_Sourceforge1(GLOBAL_ID, NAME, FORMAT, URL);
		list.getCorpusList().add(sourceforge1);
		CorpusInfo sourceforge3 = new CorpusInfo_Sourceforge3(GLOBAL_ID, NAME, FORMAT, URL);
		list.getCorpusList().add(sourceforge3);
		
		// Save as XML
		String xml = SaveAsXML.obj2string(list);
		System.out.println(xml);
	}

}
