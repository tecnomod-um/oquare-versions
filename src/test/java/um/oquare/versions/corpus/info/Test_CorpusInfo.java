package um.oquare.versions.corpus.info;

import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import org.junit.Test;

import um.library.xml.SaveAsXML;

public class Test_CorpusInfo {

	private static String GLOBAL_ID = "1";
	private static String NAME = "test";
	private static String FORMAT = "OWL";
	private static String URL = "http:...";
	
	private static String BIOPORTAL_ACRONYM = "XAO";
	
	@Test
	public void test_SourceForge1() throws UnsupportedEncodingException, JAXBException {
	
		CorpusInfoList list = new CorpusInfoList();
		CorpusInfo sourceforge1 = new CorpusInfo_Sourceforge1(GLOBAL_ID, NAME, FORMAT, URL);
		list.getCorpusList().add(sourceforge1);
		
		// Save as XML
		String xml = SaveAsXML.obj2string(list);
		System.out.println(xml);
		
	}

	@Test
	public void test_SourceForge3() throws UnsupportedEncodingException, JAXBException {
		CorpusInfoList list = new CorpusInfoList();
		CorpusInfo sourceforge3 = new CorpusInfo_Sourceforge3(GLOBAL_ID, NAME, FORMAT, URL);
		list.getCorpusList().add(sourceforge3);
		
		// Save as XML
		String xml = SaveAsXML.obj2string(list);
		System.out.println(xml);
	}
	
	@Test
	public void test_SourceBioportal() throws UnsupportedEncodingException, JAXBException {
		CorpusInfoList list = new CorpusInfoList();
		CorpusInfo bioportal = new CorpusInfo_BioPortal(BIOPORTAL_ACRONYM, NAME, FORMAT);
		list.getCorpusList().add(bioportal);
		
		// Save as XML
		String xml = SaveAsXML.obj2string(list);
		System.out.println(xml);
	}
	
}
