package um.library.xml;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.jdom.Document;
import org.jdom.Element;
import org.jdom.JDOMException;
import org.jdom.input.SAXBuilder;

public class SaveAsXML {

	private static SAXBuilder sb = new SAXBuilder();
	
	public static File obj2tmpfile(Object object) throws JAXBException,
			IOException {

		// STEP 1: create the temp file
		File tmpFile = File.createTempFile("tmp", ".xml");

		// STEP 2: create the XML in the output file
		JAXBContext jc = JAXBContext.newInstance(object.getClass());
		Marshaller marshaller = jc.createMarshaller();
		marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
		marshaller.marshal(object, tmpFile);

		// STEP 3: return the tmp file
		return tmpFile;

	}

	public static void obj2file(Object object, File outputFile)
			throws JAXBException {

		// STEP 1: create the XML in the output file
		JAXBContext jc = JAXBContext.newInstance(object.getClass());
		Marshaller marshaller = jc.createMarshaller();
		marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
		marshaller.marshal(object, outputFile);

	}

	public static String obj2string(Object object) throws JAXBException,
			UnsupportedEncodingException {

		// STEP 1: create string ouput stream
		ByteArrayOutputStream os = new ByteArrayOutputStream();

		// STEP 2: create the XML in the output stream
		JAXBContext jc = JAXBContext.newInstance(object.getClass());
		Marshaller marshaller = jc.createMarshaller();
		marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
		marshaller.marshal(object, os);

		// STEP 3: copy output stream to string and return
		String aString = new String(os.toByteArray(), "UTF-8");
		return aString;

	}
	
	public static Element obj2element (Object object) throws JAXBException, JDOMException, IOException {
		String xmlString = obj2string(object);
    	Document doc = sb.build(new StringReader(xmlString));
    	Element e = doc.getRootElement();
    	e.detach();
    	return e;
	}

}
