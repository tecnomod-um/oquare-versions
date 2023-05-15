package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class BubastisReport2Ontologies implements Serializable {
	
	private static final long serialVersionUID = 8112278302643154777L;
	
	private OquareGeneralInformation ontology1;
	private OquareGeneralInformation ontology2;
	private BubastisDiffSummary bubastisDiffSummary;
	
	public BubastisReport2Ontologies() {
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public OquareGeneralInformation getOntology1() {
		return ontology1;
	}
	
	public void setOntology1(OquareGeneralInformation ontology1) {
		this.ontology1 = ontology1;
	}

	@XmlElement
	public OquareGeneralInformation getOntology2() {
		return ontology2;
	}
	
	public void setOntology2(OquareGeneralInformation ontology2) {
		this.ontology2 = ontology2;
	}
	
	@XmlElement
	public BubastisDiffSummary getBubastisDiffSummary() {
		return bubastisDiffSummary;
	}
	
	public void setBubastisDiffSummary(BubastisDiffSummary bubastisDiffSummary) {
		this.bubastisDiffSummary = bubastisDiffSummary;
	}
	
	
}
