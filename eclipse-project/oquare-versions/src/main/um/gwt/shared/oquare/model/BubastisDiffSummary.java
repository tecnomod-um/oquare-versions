package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="diffSummary")
public class BubastisDiffSummary implements Serializable {

	private static final long serialVersionUID = -1161415160602100108L;
	
	private Integer numberChangedClasses;
	private Integer numberNewClasses;
	private Integer numberDeletedClasses;
	
	public BubastisDiffSummary() {
	}

	// GETTTERS AND SETTERS

	@XmlElement(name="numberChangedClasses")
	public Integer getNumberChangedClasses() {
		return numberChangedClasses;
	}

	public void setNumberChangedClasses(Integer numberChangedClasses) {
		this.numberChangedClasses = numberChangedClasses;
	}

	@XmlElement(name="numberNewClasses")
	public Integer getNumberNewClasses() {
		return numberNewClasses;
	}

	public void setNumberNewClasses(Integer numberNewClasses) {
		this.numberNewClasses = numberNewClasses;
	}

	@XmlElement(name="numberDeletedClasses")
	public Integer getNumberDeletedClasses() {
		return numberDeletedClasses;
	}

	public void setNumberDeletedClasses(Integer numberDeletedClasses) {
		this.numberDeletedClasses = numberDeletedClasses;
	}

}