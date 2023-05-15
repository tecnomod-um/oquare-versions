package um.gwt.shared.oquare.ws;

import java.io.Serializable;
import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class VersionInfo implements Serializable, Comparable<VersionInfo> {

	private static final long serialVersionUID = -4937199367510298497L;
	
	private String url;
	private Date date;
	private String description;
	private Integer id;
	
	protected VersionInfo () {
	}
	
	public VersionInfo(String url, Date date, String description, Integer id) {
		setUrl(url);
		setDate(date);
		setDescription(description);
		setId(id);
	}
	
	public VersionInfo(String url, String description, Integer id) {
		this(url, null, description, id);
	}	
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public String getUrl() {
		return url;
	}
	
	public void setUrl(String url) {
		this.url = url;
	}

	@XmlElement
	public Date getDate() {
		return date;
	}
	
	public void setDate(Date date) {
		this.date = date;
	}
	
	@XmlElement
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@XmlElement
	public Integer getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}

	// COMPARABLE METHODS
	
	public int compareTo(VersionInfo o) {
		return this.getId().compareTo(o.getId());
	}	
	
	// OTHER METHODS
	
	public String getAccronym () {
		String acc = getDescription();
		if ( acc.contains("-") ) {
			acc = acc.split("-")[0].trim();
		}
		return acc;
	}
	
}
