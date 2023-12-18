package um.gwt.shared.corpusgen.ontology;

import java.io.Serializable;
import java.util.Date;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlTransient;

@XmlRootElement
@XmlTransient
@XmlSeeAlso({OntologyVersionSourceforge.class, OntologyVersionBioPortal.class})
public abstract class OntologyVersion implements Serializable {

	private static final long serialVersionUID = -3754809272585969005L;
	
	private String idGlobal;
	private String idVersion;
	private String name;
	private String url;
	private Date date;
	private String format;

	protected OntologyVersion() {
	}

	public OntologyVersion(String idGlobal, String idVersion, String name, String url, Date date, String format) {
		this.idGlobal = idGlobal;
		this.idVersion = idVersion;
		this.name = name;
		this.url = url;
		this.date = (Date) date.clone();
		this.format = format;
	}

	// GETTERS Y SETTERS

	@XmlAttribute
	public String getIdGlobal() {
		return idGlobal;
	}

	public void setIdGlobal(String idGlobal) {
		this.idGlobal = idGlobal;
	}

	@XmlAttribute
	public String getIdVersion() {
		return idVersion;
	}

	public void setIdVersion(String idVersion) {
		this.idVersion = idVersion;
	}

	@XmlElement
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@XmlElement
	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	@XmlElement
	public Date getDate() {
		return (Date) date.clone();
	}

	public void setDate(Date date) {
		this.date = date;
	}
	
	@XmlElement
	public String getFormat() {
		return format;
	}
	
	public void setFormat(String format) {
		this.format = format;
	}

	// TOSTRING

	@Override
	public String toString() {
		return getClass().getName() + " [idGlobal=" + idGlobal + ", idVersion="
				+ idVersion + ", name=" + name + ", url=" + url + ", date="
				+ date + ", format="+ format + "]";
	}
	
}
