package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareModelOperability implements Serializable {

	private static final long serialVersionUID = 7940551748715363247L;

	private Double Operability;
	
	private Double Lerneability;
	
	public OquareModelOperability () {
		
	}
	
	// GETTERS AND SETTERS
	
	@XmlAttribute
	public Double getOperability() {
		return Operability;
	}
	
	public void setOperability(Double operability) {
		Operability = operability;
	}
	
	@XmlElement
	public Double getLerneability() {
		return Lerneability;
	}
	
	public void setLerneability(Double lerneability) {
		Lerneability = lerneability;
	}
	
}
