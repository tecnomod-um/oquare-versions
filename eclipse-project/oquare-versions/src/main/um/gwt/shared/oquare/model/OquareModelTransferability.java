package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareModelTransferability implements Serializable { 

	private static final long serialVersionUID = 6817535384555780443L;

	private Double Transferability;
	
	private Double Adaptability;
	
	public OquareModelTransferability() {
		
	}
	
	// GETTERS AND SETTERS
	
	@XmlAttribute
	public Double getTransferability() {
		return Transferability;
	}
	
	public void setTransferability(Double transferability) {
		Transferability = transferability;
	}
	
	@XmlElement
	public Double getAdaptability() {
		return Adaptability;
	}
	
	public void setAdaptability(Double adaptability) {
		Adaptability = adaptability;
	}
	
}
