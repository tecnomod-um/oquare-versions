package um.gwt.shared.corpusgen.ontology;

import java.io.Serializable;
import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OntologyVersionSourceforge extends OntologyVersion implements Serializable {

	private static final long serialVersionUID = 3142158206277223130L;
	
	private String commiter;
	
	@SuppressWarnings("unused")
	private OntologyVersionSourceforge () {
		super();
	}
	
	public OntologyVersionSourceforge(String idGlobal, String idVersion, String name,
			String url, Date date, String commiter, String format) {
		super(idGlobal, idVersion, name, url, date, format);
		this.commiter = commiter;
	}

	// GETTER AND SETTER
	
	@XmlElement
	public String getCommiter() {
		return commiter;
	}
	
	public void setCommiter(String commiter) {
		this.commiter = commiter;
	}

	// TOSTRING
	
	@Override
	public String toString() {
		return super.toString()+" [commiter=" + commiter + "]";
	}

	
}
