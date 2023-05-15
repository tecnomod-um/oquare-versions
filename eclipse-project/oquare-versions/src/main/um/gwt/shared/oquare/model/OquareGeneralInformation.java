package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;


@XmlRootElement
public class OquareGeneralInformation implements Serializable {

	private static final long serialVersionUID = -2202747498857488763L;
	
	private OntologyVersionDownloadInformation ontologyInformation;
	//private String description;
	//private File ontology;
	
	public OquareGeneralInformation() {
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public OntologyVersionDownloadInformation getOntologyInformation() {
		return ontologyInformation;
	}
	
	public void setOntologyInformation(OntologyVersionDownloadInformation ontologyInformation) {
		this.ontologyInformation = ontologyInformation;
	}
	
	/*@XmlElement
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@XmlElement
	public File getOntology() {
		return ontology;
	}
	
	public void setOntology(File ontology) {
		this.ontology = ontology;
	}*/
	
}
