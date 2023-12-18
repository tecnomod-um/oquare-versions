package um.gwt.shared.corpusgen.ontology;

import java.io.Serializable;
import java.util.LinkedList;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OntologyVersionDownloadInformation implements Serializable  {
	
	private static final long serialVersionUID = -2248419758282828062L;
	
	private String localPath;
	private OntologyVersion ontologyVersion;
	private LinkedList<String> comments;
	
	public OntologyVersionDownloadInformation() {
		this.comments = new LinkedList<String>();
	}
	
	public OntologyVersionDownloadInformation(OntologyVersion ontologyVersion, String localPath) {
		this();
		setOntologyVersion(ontologyVersion);
		setLocalPath(localPath);
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public OntologyVersion getOntologyVersion() {
		return ontologyVersion;
	}
	
	public void setOntologyVersion(OntologyVersion ontologyVersion) {
		this.ontologyVersion = ontologyVersion;
	}
	
	@XmlElement
	public String getLocalPath() {
		return localPath;
	}
	
	public void setLocalPath(String localPath) {
		this.localPath = localPath;
	}
	
	@XmlElement
	public LinkedList<String> getComments() {
		return comments;
	}
	
	public void setComments(LinkedList<String> comments) {
		this.comments = comments;
	}
	
	public void addComment(String comment) {
		this.comments.add(comment);
	}
	
}
