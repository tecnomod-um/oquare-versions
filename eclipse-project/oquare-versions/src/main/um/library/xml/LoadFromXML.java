package um.library.xml;

import java.io.File;
import java.io.StringReader;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.jdom.Element;
import org.jdom.output.XMLOutputter;

public class LoadFromXML {

	public static Object file2obj(@SuppressWarnings("rawtypes") Class objClass, File inputXmlFile) throws JAXBException {
		JAXBContext jaxbContext = JAXBContext.newInstance(objClass);
		Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
		return unmarshaller.unmarshal(inputXmlFile);
	}

	public static Object string2obj( @SuppressWarnings("rawtypes") Class objClass, String inputXml) throws JAXBException {
		JAXBContext jaxbContext = JAXBContext.newInstance(objClass);
		Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
		return unmarshaller.unmarshal(new StringReader(inputXml));
	}
	
	public static Object element2obj(@SuppressWarnings("rawtypes") Class objClass, Element element) throws JAXBException {
		XMLOutputter outp = new XMLOutputter();
		String s = outp.outputString(element);
		return string2obj(objClass, s);
	}
	
}
