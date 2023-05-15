package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareModelStructural implements Serializable {

	private static final long serialVersionUID = -2381024634733312129L;

	private Double Structural;
	
	private Double Formalisation;
	private Double FormalRelationSupport;
	private Double Cohesion;
	private Double Consistency;
	private Double Redundancy;
	private Double Tagledness;
	
	public OquareModelStructural () {
		
	}
	
	// GETTERS AND SETTERS
	
	@XmlAttribute
	public Double getStructural() {
		return Structural;
	}
	
	public void setStructural(Double structural) {
		Structural = structural;
	}
	
	@XmlElement
	public Double getFormalisation() {
		return Formalisation;
	}
	
	public void setFormalisation(Double formalisation) {
		Formalisation = formalisation;
	}
	
	@XmlElement
	public Double getFormalRelationSupport() {
		return FormalRelationSupport;
	}
	
	public void setFormalRelationSupport(Double formalRelationSupport) {
		FormalRelationSupport = formalRelationSupport;
	}
	
	@XmlElement
	public Double getCohesion() {
		return Cohesion;
	}
	
	public void setCohesion(Double cohesion) {
		Cohesion = cohesion;
	}
	
	@XmlElement
	public Double getConsistency() {
		return Consistency;
	}
	
	public void setConsistency(Double consistency) {
		Consistency = consistency;
	}
	
	@XmlElement
	public Double getRedundancy() {
		return Redundancy;
	}

	public void setRedundancy(Double redundancy) {
		Redundancy = redundancy;
	}
	
	@XmlElement
	public Double getTagledness() {
		return Tagledness;
	}
	
	public void setTagledness(Double tagledness) {
		Tagledness = tagledness;
	}
	
}
