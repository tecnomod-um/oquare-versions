package um.gwt.shared.oquare.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class BubastisReport implements Serializable {
	
	private static final long serialVersionUID = -1264803265747770605L;
	
	private List<BubastisReport2Ontologies> reports;
	
	public BubastisReport() {
		this.reports = new ArrayList<BubastisReport2Ontologies>();
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement(name="report2ontologies")
	public List<BubastisReport2Ontologies> getReports() {
		return reports;
	}
	
	public void setReports(List<BubastisReport2Ontologies> reports) {
		this.reports = reports;
	}
	
}
