package um.oquare.versions.tools;

import java.io.File;
import java.io.UnsupportedEncodingException;

import javax.xml.bind.JAXBException;

import um.gwt.shared.oquare.model.BubastisDiffSummary;
import um.library.xml.LoadFromXML;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;

public class BubastisRestWrapper {

	private static final String BUBASTIS_URL = "http://koke.no-ip.org:8080/bubastis-ws/rest/bubastis/diffSummary?ontology1ServerPath={PARAM1}&ontology2ServerPath={PARAM2}";
	
	public static BubastisDiffSummary applyBubastis ( File ontology1File, File ontology2File ) throws UnsupportedEncodingException, JAXBException {
		String url = BUBASTIS_URL.replace("{PARAM1}", java.net.URLEncoder.encode(ontology1File.getAbsolutePath(), "UTF-8"));
		url = url.replace("{PARAM2}", java.net.URLEncoder.encode(ontology2File.getAbsolutePath(), "UTF-8"));
		System.out.println(url);
		// Create the client
		Client client = Client.create();
		WebResource webResource = client.resource(url);
		// Get the response
		ClientResponse response = webResource.accept("text/xml").get(ClientResponse.class);
		if (response.getStatus() != 200) {
		   throw new RuntimeException("Failed : HTTP error code : "+ response.getStatus());
		}
		String output = response.getEntity(String.class);
		BubastisDiffSummary result = (BubastisDiffSummary) LoadFromXML.string2obj(BubastisDiffSummary.class, output);
		return result;
	}
	
}
