package um.gwt.shared.corpusgen.ontology;

import java.io.Serializable;
import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OntologyVersionBioPortal extends OntologyVersion implements Serializable {

	private static final long serialVersionUID = 7911604139650356278L;
	
	String description = null;
    String contactEmail = null;
    String homePage = null;
	
	@SuppressWarnings("unused")
	private OntologyVersionBioPortal () {
		super();
	}
	
	public OntologyVersionBioPortal(String idGlobal, String idVersion, String name,
			String url, Date date, String commiter, String format, String description,
			String contactEmail, String homePage) {
		super(idGlobal, idVersion, name, url, date, format);
		this.description = description;
		this.contactEmail = contactEmail;
		this.homePage = homePage;
	}

	// GETTER AND SETTER
	
	@XmlElement
	public String getDescription() {
		return description;
	}
	
	@XmlElement
	public String getContactEmail() {
		return contactEmail;
	}
	
	@XmlElement
	public String getHomePage() {
		return homePage;
	}

	// TOSTRING
	
	@Override
	public String toString() {
		return super.toString()+" [description=" + description + " contactEmail=" + contactEmail + " homePage=" + homePage +"]";
	}
	
}
