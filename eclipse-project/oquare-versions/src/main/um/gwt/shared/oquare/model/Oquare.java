package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Oquare implements Serializable {

	private static final long serialVersionUID = 8434152664999470152L;
	
	private OquareScaleConfiguration oquareScaleConfiguration;
	private OquareGeneralInformation oquareGeneralInformation;
	private OquarePerformanceInformation oquarePerformanceInformation;
	private OquareBasicMetrics oquareBasicMetrics;
	private OquareMetrics oquareMetrics;
	private OquareMetrics oquareMetricsScaled;
	private OquareMetrics oquareMetricsDynamic;
	private OquareModel oquareModel;
	
	public Oquare () {
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public OquareScaleConfiguration getOquareScaleConfiguration() {
		return oquareScaleConfiguration;
	}
	
	public void setOquareScaleConfiguration(OquareScaleConfiguration oquareScaleConfiguration) {
		this.oquareScaleConfiguration = oquareScaleConfiguration;
	}
	
	@XmlElement
	public OquareGeneralInformation getOquareGeneralInformation() {
		return oquareGeneralInformation;
	}
	
	public void setOquareGeneralInformation(
			OquareGeneralInformation oquareGeneralInformation) {
		this.oquareGeneralInformation = oquareGeneralInformation;
	}
	
	@XmlElement
	public OquarePerformanceInformation getOquarePerformanceInformation() {
		return oquarePerformanceInformation;
	}
	
	public void setOquarePerformanceInformation(
			OquarePerformanceInformation oquarePerformanceInformation) {
		this.oquarePerformanceInformation = oquarePerformanceInformation;
	}
	
	@XmlElement
	public OquareBasicMetrics getOquareBasicMetrics() {
		return oquareBasicMetrics;
	}
	
	public void setOquareBasicMetrics(OquareBasicMetrics oquareBasicMetrics) {
		this.oquareBasicMetrics = oquareBasicMetrics;
	}
	
	@XmlElement
	public OquareMetrics getOquareMetrics() {
		return oquareMetrics;
	}
	
	public void setOquareMetrics(OquareMetrics oquareMetrics) {
		this.oquareMetrics = oquareMetrics;
	}
	
	@XmlElement
	public OquareMetrics getOquareMetricsScaled() {
		return oquareMetricsScaled;
	}
	
	public void setOquareMetricsScaled(OquareMetrics oquareMetricsScaled) {
		this.oquareMetricsScaled = oquareMetricsScaled;
	}

	@XmlElement
	public OquareModel getOquareModel() {
		return oquareModel;
	}
	
	public void setOquareModel(OquareModel oquareModel) {
		this.oquareModel = oquareModel;
	}

	@XmlElement
	public OquareMetrics getOquareMetricsDynamic() {
		return oquareMetricsDynamic;
	}

	public void setOquareMetricsDynamic(OquareMetrics oquareMetricsDynamic) {
		this.oquareMetricsDynamic = oquareMetricsDynamic;
	}
	
	public void setValueToMetric(String metric, Double value) {
		if (oquareMetricsDynamic == null) {
			oquareMetricsDynamic = new OquareMetrics();
		}
		oquareMetricsDynamic.setValueToMetric(metric, value);
	}

}
