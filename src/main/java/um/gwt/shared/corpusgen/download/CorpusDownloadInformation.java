package um.gwt.shared.corpusgen.download;

import java.io.Serializable;
import java.util.LinkedList;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;

@XmlRootElement
public class CorpusDownloadInformation implements Serializable {

	private static final long serialVersionUID = -2175307003208474109L;

	private LinkedList<OntologyVersionDownloadInformation> successesful;
	private LinkedList<OntologyVersionDownloadInformation> error;
	
	public CorpusDownloadInformation() {
		this.successesful = new LinkedList<OntologyVersionDownloadInformation>();
		this.error = new LinkedList<OntologyVersionDownloadInformation>();
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public LinkedList<OntologyVersionDownloadInformation> getSuccessesful() {
		return successesful;
	}
	
	public void setSuccessesful(LinkedList<OntologyVersionDownloadInformation> successesful) {
		this.successesful = successesful;
	}
	
	@XmlElement
	public LinkedList<OntologyVersionDownloadInformation> getError() {
		return error;
	}
	
	public void setError(LinkedList<OntologyVersionDownloadInformation> error) {
		this.error = error;
	}
	
}
