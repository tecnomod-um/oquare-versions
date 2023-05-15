package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareModel implements Serializable {

	private static final long serialVersionUID = 4606699235885699269L;
	
	private Double OquareValue;
	private OquareModelFunctionalAdequacy oquareModelFunctionalAdequacy;
	private OquareModelMaintainability oquareModelMaintainability;
	private OquareModelReliability oquareModelReliability;
	private OquareModelOperability oquareModelOperability;
	private OquareModelStructural oquareModelStructural;
	private OquareModelTransferability oquareModelTransferability;
	private OquareModelCompatibility oquareModelCompatibility;

	public OquareModel() {

	}

	// GETTERS AND SETTERS

	@XmlAttribute
	public Double getOquareValue() {
		return OquareValue;
	}

	public void setOquareValue(Double oquareValue) {
		OquareValue = oquareValue;
	}

	@XmlElement
	public OquareModelFunctionalAdequacy getOquareModelFunctionalAdequacy() {
		return oquareModelFunctionalAdequacy;
	}

	public void setOquareModelFunctionalAdequacy(
			OquareModelFunctionalAdequacy oquareModelFunctionalAdequacy) {
		this.oquareModelFunctionalAdequacy = oquareModelFunctionalAdequacy;
	}

	@XmlElement
	public OquareModelMaintainability getOquareModelMaintainability() {
		return oquareModelMaintainability;
	}

	public void setOquareModelMaintainability(
			OquareModelMaintainability oquareModelMaintainability) {
		this.oquareModelMaintainability = oquareModelMaintainability;
	}

	@XmlElement
	public OquareModelReliability getOquareModelReliability() {
		return oquareModelReliability;
	}

	public void setOquareModelReliability(
			OquareModelReliability oquareModelReliability) {
		this.oquareModelReliability = oquareModelReliability;
	}

	@XmlElement
	public OquareModelOperability getOquareModelOperability() {
		return oquareModelOperability;
	}

	public void setOquareModelOperability(
			OquareModelOperability oquareModelOperability) {
		this.oquareModelOperability = oquareModelOperability;
	}

	@XmlElement
	public OquareModelStructural getOquareModelStructural() {
		return oquareModelStructural;
	}

	public void setOquareModelStructural(
			OquareModelStructural oquareModelStructural) {
		this.oquareModelStructural = oquareModelStructural;
	}

	@XmlElement
	public OquareModelTransferability getOquareModelTransferability() {
		return oquareModelTransferability;
	}

	public void setOquareModelTransferability(
			OquareModelTransferability oquareModelTransferability) {
		this.oquareModelTransferability = oquareModelTransferability;
	}

	@XmlElement
	public OquareModelCompatibility getOquareModelCompatibility() {
		return oquareModelCompatibility;
	}

	public void setOquareModelCompatibility(
			OquareModelCompatibility oquareModelCompatibility) {
		this.oquareModelCompatibility = oquareModelCompatibility;
	}

}
