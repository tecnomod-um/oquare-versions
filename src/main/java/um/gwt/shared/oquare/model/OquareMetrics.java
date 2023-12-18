package um.gwt.shared.oquare.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareMetrics implements Serializable {

	private static final long serialVersionUID = -8858406298683364834L;
	
	private Double ANOnto;
	private Double AROnto;
	private Double CBOOnto;
	private Double CBOnto2;
	private Double CROnto;
	private Double DITOnto;
	private Double INROnto;
	private Double LCOMOnto;
	private Double NACOnto;
	private Double NOCOnto;
	private Double NOMOnto;
	private Double RFCOnto;
	private Double PROnto;
	private Double TMOnto;
	private Double TMOnto2;
	private Double POnto;
	private Double RROnto;
	private Double WMCOnto;
	private Double WMCOnto2;
	
	public OquareMetrics() {
		
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public Double getWMCOnto2() {
		return WMCOnto2;
	}
	
	public void setWMCOnto2(Double wMCOnto2) {
		WMCOnto2 = wMCOnto2;
	}
	
	@XmlElement
	public Double getPOnto() {
		return POnto;
	}
	
	public void setPOnto(Double pOnto) {
		POnto = pOnto;
	}
	
	@XmlElement
	public Double getTMOnto2() {
		return TMOnto2;
	}
	
	public void setTMOnto2(Double tMOnto2) {
		TMOnto2 = tMOnto2;
	}
	
	@XmlElement
	public Double getPROnto() {
		return PROnto;
	}
	
	public void setPROnto(Double pROnto) {
		PROnto = pROnto;
	}
	
	@XmlElement
	public Double getCBOnto2() {
		return CBOnto2;
	}
	
	public void setCBOnto2(Double cBOnto2) {
		CBOnto2 = cBOnto2;
	}
	
	@XmlElement
	public Double getLCOMOnto() {
		return LCOMOnto;
	}
	
	public void setLCOMOnto(Double lCOMOnto) {
		LCOMOnto = lCOMOnto;
	}
	
	@XmlElement
	public Double getWMCOnto() {
		return WMCOnto;
	}
	
	public void setWMCOnto(Double wMCOnto) {
		WMCOnto = wMCOnto;
	}
	
	@XmlElement
	public Double getDITOnto() {
		return DITOnto;
	}
	
	public void setDITOnto(Double dITOnto) {
		DITOnto = dITOnto;
	}
	
	@XmlElement
	public Double getNACOnto() {
		return NACOnto;
	}
	
	public void setNACOnto(Double nACOnto) {
		NACOnto = nACOnto;
	}
	
	@XmlElement
	public Double getNOCOnto() {
		return NOCOnto;
	}
	
	public void setNOCOnto(Double nOCOnto) {
		NOCOnto = nOCOnto;
	}
	
	@XmlElement
	public Double getCBOOnto() {
		return CBOOnto;
	}
	
	public void setCBOOnto(Double cBOOnto) {
		CBOOnto = cBOOnto;
	}
	
	@XmlElement
	public Double getRFCOnto() {
		return RFCOnto;
	}
	
	public void setRFCOnto(Double rFCOnto) {
		RFCOnto = rFCOnto;
	}
	
	@XmlElement
	public Double getNOMOnto() {
		return NOMOnto;
	}
	
	public void setNOMOnto(Double nOMOnto) {
		NOMOnto = nOMOnto;
	}
	
	@XmlElement
	public Double getRROnto() {
		return RROnto;
	}
	
	public void setRROnto(Double rROnto) {
		RROnto = rROnto;
	}
	
	@XmlElement
	public Double getAROnto() {
		return AROnto;
	}

	public void setAROnto(Double aROnto) {
		AROnto = aROnto;
	}
	
	@XmlElement
	public Double getINROnto() {
		return INROnto;
	}
	
	public void setINROnto(Double iNROnto) {
		INROnto = iNROnto;
	}
	
	@XmlElement
	public Double getCROnto() {
		return CROnto;
	}
	
	public void setCROnto(Double cROnto) {
		CROnto = cROnto;
	}
	
	@XmlElement
	public Double getANOnto() {
		return ANOnto;
	}
	
	public void setANOnto(Double aNOnto) {
		ANOnto = aNOnto;
	}
	
	@XmlElement
	public Double getTMOnto() {
		return TMOnto;
	}
	
	public void setTMOnto(Double tMOnto) {
		TMOnto = tMOnto;
	}
	
	public List<String> getMetricNames() {
		LinkedList<String> nameList = new LinkedList<String>();
		
		nameList.addLast("ANOnto");
		nameList.addLast("AROnto");
		nameList.addLast("CBOOnto");
		nameList.addLast("CBOnto2");
		nameList.addLast("CROnto");
		nameList.addLast("DITOnto");
		nameList.addLast("INROnto");
		nameList.addLast("LCOMOnto");
		nameList.addLast("NACOnto");
		nameList.addLast("NOCOnto");
		nameList.addLast("NOMOnto");
		nameList.addLast("RFCOnto");
		nameList.addLast("PROnto");
		nameList.addLast("TMOnto");
		nameList.addLast("TMOnto2");
		nameList.addLast("POnto");
		nameList.addLast("RROnto");
		nameList.addLast("WMCOnto");
		nameList.addLast("WMCOnto2");
		
		return nameList;
	}
	
	public List<Double> getMetricValues() {
		List<String> metrics = getMetricNames();
		LinkedList<Double> values = new LinkedList<>();
		for (String metric : metrics) {
			values.addLast(getMetricValue(metric));
		}
		return values;
	}
	
	public void setValueToMetric(String metric, Double value) {
		switch(metric) {
			case "ANOnto":
				setANOnto(value);
				break;
			case "AROnto":
				setAROnto(value);
				break;
			case "CBOOnto":
				setCBOOnto(value);
				break;
			case "CBOnto2":
				setCBOnto2(value);
				break;
			case "CROnto":
				setCROnto(value);
				break;
			case "DITOnto":
				setDITOnto(value);
				break;
			case "INROnto":
				setINROnto(value);
				break;
			case "LCOMOnto":
				setLCOMOnto(value);
				break;
			case "NACOnto":
				setNACOnto(value);
				break;
			case "NOCOnto":
				setNOCOnto(value);
				break;
			case "NOMOnto":
				setNOMOnto(value);
				break;
			case "RFCOnto":
				setRFCOnto(value);
				break;
			case "PROnto":
				setPROnto(value);
				break;
			case "TMOnto":
				setTMOnto(value);
				break;
			case "TMOnto2":
				setTMOnto2(value);
				break;
			case "POnto":
				setPOnto(value);
				break;
			case "RROnto":
				setRROnto(value);
				break;
			case "WMCOnto":
				setWMCOnto(value);
				break;
			case "WMCOnto2":
				setWMCOnto2(value);
				break;
			}
	}
	
	public Double getMetricValue(String metric) {
		switch(metric) {
			case "ANOnto":
				return ANOnto;
			case "AROnto":
				return AROnto;
			case "CBOOnto":
				return CBOOnto;
			case "CBOnto2":
				return CBOnto2;
			case "CROnto":
				return CROnto;
			case "DITOnto":
				return DITOnto;
			case "INROnto":
				return INROnto;
			case "LCOMOnto":
				return LCOMOnto;
			case "NACOnto":
				return NACOnto;
			case "NOCOnto":
				return NOCOnto;
			case "NOMOnto":
				return NOMOnto;
			case "RFCOnto":
				return RFCOnto;
			case "PROnto":
				return PROnto;
			case "TMOnto":
				return TMOnto;
			case "TMOnto2":
				return TMOnto2;
			case "POnto":
				return POnto;
			case "RROnto":
				return RROnto;
			case "WMCOnto":
				return WMCOnto;
			case "WMCOnto2":
				return WMCOnto2;
			}
		return null;
	}
	
}
