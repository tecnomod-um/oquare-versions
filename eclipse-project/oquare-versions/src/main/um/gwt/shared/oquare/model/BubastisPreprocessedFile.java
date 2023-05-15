package um.gwt.shared.oquare.model;

import java.io.File;
import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;


@XmlRootElement
public class BubastisPreprocessedFile implements Serializable {
	
	private static final long serialVersionUID = -6280124374281784836L;
	
	private OntologyVersionDownloadInformation ontologyInformation1;
	private File ontologyFile1;
	private OntologyVersionDownloadInformation ontologyInformation2;
	private File ontologyFile2;
	
	public BubastisPreprocessedFile () {
	}
	
	public BubastisPreprocessedFile(OntologyVersionDownloadInformation ontologyInformation1, File ontologyFile1, OntologyVersionDownloadInformation ontologyInformation2,  File ontologyFile2) {
		this.ontologyInformation1 = ontologyInformation1;
		this.ontologyFile1 = ontologyFile1;
		this.ontologyInformation2 = ontologyInformation2;
		this.ontologyFile2 = ontologyFile2;
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public OntologyVersionDownloadInformation getOntologyInformation1() {
		return ontologyInformation1;
	}
	
	public void setOntologyInformation1(
			OntologyVersionDownloadInformation ontologyInformation1) {
		this.ontologyInformation1 = ontologyInformation1;
	}
	
	@XmlElement
	public File getOntologyFile1() {
		return ontologyFile1;
	}
	
	public void setOntologyFile1(File ontologyFile1) {
		this.ontologyFile1 = ontologyFile1;
	}
	
	@XmlElement
	public OntologyVersionDownloadInformation getOntologyInformation2() {
		return ontologyInformation2;
	}
	
	public void setOntologyInformation2(
			OntologyVersionDownloadInformation ontologyInformation2) {
		this.ontologyInformation2 = ontologyInformation2;
	}
	
	@XmlElement
	public File getOntologyFile2() {
		return ontologyFile2;
	}
	
	public void setOntologyFile2(File ontologyFile2) {
		this.ontologyFile2 = ontologyFile2;
	}
	
}
