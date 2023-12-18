package um.gwt.shared.oquare.model;

import java.io.Serializable;
import java.util.Map;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import um.gwt.shared.oquare.astrid.Scale;

@XmlRootElement
public class OquareScaleConfiguration implements Serializable {
	
	private static final long serialVersionUID = -5716044286801538399L;
	
	private Map<String, Scale> scaleMapByMetrics = null;
	
	public OquareScaleConfiguration () {
	}
		
	// GETTERS AND SETTERS
	
	@XmlElement
	public Map<String, Scale> getScaleMapByMetrics() {
		return scaleMapByMetrics;
	}
	
	public void setScaleMapByMetrics(Map<String, Scale> scaleMapByMetrics) {
		this.scaleMapByMetrics = scaleMapByMetrics;
	}
	
}
