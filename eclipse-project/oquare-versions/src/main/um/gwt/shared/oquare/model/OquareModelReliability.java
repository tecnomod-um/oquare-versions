package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareModelReliability implements Serializable {

	private static final long serialVersionUID = -6809396647524731766L;

	private Double Reliability;
	
	private Double Recoverability;
	private Double Availability;
	
	public OquareModelReliability () {
		
	}
	
	// GETTERS AND SETTERS
	
	@XmlAttribute
	public Double getReliability() {
		return Reliability;
	}
	
	public void setReliability(Double reliability) {
		Reliability = reliability;
	}
	
	@XmlElement
	public Double getRecoverability() {
		return Recoverability;
	}
	
	public void setRecoverability(Double recoverability) {
		Recoverability = recoverability;
	}
	
	@XmlElement
	public Double getAvailability() {
		return Availability;
	}
	
	public void setAvailability(Double availability) {
		Availability = availability;
	}
	
}
