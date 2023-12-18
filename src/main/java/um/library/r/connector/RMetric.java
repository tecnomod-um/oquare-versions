package um.library.r.connector;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class RMetric {
	private String metricName;
	private Collection<String> ontologies;
	private Collection<Double> kvalues;
	
	public RMetric(String metricName) {
		this.metricName = metricName;
		ontologies = new ArrayList<String>();
		kvalues = new ArrayList<Double>();
	}
	
	public void addOntoKValue(String ontology, Double kValue) {
		ontologies.add(ontology);
		kvalues.add(kValue);
	}
	
	public String getMetricName() {
		return metricName;
	}
}
