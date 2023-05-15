package um.gwt.shared.corpusgen.ontology;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Ontology implements Serializable {

	private static final long serialVersionUID = -1032663917102792209L;
	
	private List<OntologyVersion> versions;
	
	public Ontology () {
		this.versions = new LinkedList<OntologyVersion>();
	}
	
	@XmlElement(name="version")
	public List<OntologyVersion> getVersions() {
		return versions;
	}
	
	public void setVersions(List<OntologyVersion> versions) {
		this.versions = versions;
	}
	
}
