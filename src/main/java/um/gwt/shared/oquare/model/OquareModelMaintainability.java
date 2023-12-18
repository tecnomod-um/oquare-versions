package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareModelMaintainability implements Serializable {

	private static final long serialVersionUID = 2577568295736141831L;

	private Double Maintainability;

	private Double Modularity;
	private Double Reusability;
	private Double Analysability;
	private Double Changeability;
	private Double ModificationStability;
	private Double Testeability;

	public OquareModelMaintainability() {
	}

	@XmlAttribute
	public Double getMaintainability() {
		return Maintainability;
	}

	public void setMaintainability(Double maintainability) {
		Maintainability = maintainability;
	}

	@XmlElement
	public Double getModularity() {
		return Modularity;
	}

	public void setModularity(Double modularity) {
		Modularity = modularity;
	}

	@XmlElement
	public Double getReusability() {
		return Reusability;
	}

	public void setReusability(Double reusability) {
		Reusability = reusability;
	}

	@XmlElement
	public Double getAnalysability() {
		return Analysability;
	}

	public void setAnalysability(Double analysability) {
		Analysability = analysability;
	}

	@XmlElement
	public Double getChangeability() {
		return Changeability;
	}

	public void setChangeability(Double changeability) {
		Changeability = changeability;
	}

	@XmlElement
	public Double getModificationStability() {
		return ModificationStability;
	}

	public void setModificationStability(Double modificationStability) {
		ModificationStability = modificationStability;
	}

	@XmlElement
	public Double getTesteability() {
		return Testeability;
	}

	public void setTesteability(Double testeability) {
		Testeability = testeability;
	}

}
