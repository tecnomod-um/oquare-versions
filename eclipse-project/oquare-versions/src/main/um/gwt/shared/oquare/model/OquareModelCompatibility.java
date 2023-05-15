package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareModelCompatibility implements Serializable {

	private static final long serialVersionUID = 3797925385016013342L;

	private Double Compatibility;
	
	private Double Replaceability;
	
	public OquareModelCompatibility() {
		
	}
	
	// GETTERS AND SETTERS
	
	@XmlAttribute
	public Double getCompatibility() {
		return Compatibility;
	}
	
	public void setCompatibility(Double compatibility) {
		Compatibility = compatibility;
	}
	
	@XmlElement
	public Double getReplaceability() {
		return Replaceability;
	}
	
	public void setReplaceability(Double replaceability) {
		Replaceability = replaceability;
	}
	
}
