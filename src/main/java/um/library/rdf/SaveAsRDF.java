package um.library.rdf;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.shacl.ValidationReport;
import org.apache.jena.shacl.lib.ShLib;
import org.apache.jena.vocabulary.OWL;

import es.um.dis.tecnomod.oquo.dto.ObservationInfoDTO;
import es.um.dis.tecnomod.oquo.service.InstanceCreator;
import es.um.dis.tecnomod.oquo.service.RDFValidator;
import um.gwt.shared.oquare.model.Oquare;

public class SaveAsRDF {
	private static final String HIGHER_BEST_IRI = "http://purl.org/net/QualityModel#HigherBest";
	private static final String LOWER_BEST_IRI = "http://purl.org/net/QualityModel#LowerBest";
	private static final String RAW_SCALE_IRI = "https://purl.archive.org/oquo#RawScale";
	public static final String OQUO_NS = "https://purl.archive.org/oquo#";
	public static final String PROV_NS = "http://www.w3.org/ns/prov#";
	
	public static void save(Oquare oquareMetrics, File outputFile) throws FileNotFoundException {
		Model rdfModel = getRDFModel(oquareMetrics);
		ValidationReport report = RDFValidator.validate(rdfModel);
		if (!report.conforms()) {
			ShLib.printReport(report);
		}
		rdfModel.write(new FileOutputStream(outputFile), "TURTLE");
	}

	private static Model getRDFModel(Oquare oquareMetrics) {
		Map<String, String> acronymMap = getMetricAcronymMap();
		Map<String, String> rankingFunctionMap = getMetricRankingFunctionMap();
		
		Calendar timestamp = Calendar.getInstance();
		Model rdfModel = ModelFactory.createDefaultModel();
		
		String sourceDocumentIRI = oquareMetrics.getOquareGeneralInformation().getOntologyInformation().getOntologyVersion().getIdVersion();
		if (sourceDocumentIRI == null || sourceDocumentIRI.isEmpty() || sourceDocumentIRI.equals("--")) {
			sourceDocumentIRI =oquareMetrics.getOquareGeneralInformation().getOntologyInformation().getOntologyVersion().getIdGlobal();
		}
		String featureOfInterestIRI = sourceDocumentIRI;
		

		for (Entry<String, String> entry: acronymMap.entrySet()) {
			String metricAcronym = entry.getKey();
			String metricIRI = entry.getValue();
			Double metricValue = oquareMetrics.getOquareMetrics().getMetricValue(metricAcronym);
			if (metricValue != null) {
				ObservationInfoDTO observationInfo = new ObservationInfoDTO();
				observationInfo.setFeatureOfInterestIRI(featureOfInterestIRI);
				observationInfo.setFeatureOfInterestTypeIRI(OWL.Ontology.getURI());
				observationInfo.setInstrumentIRI(null);
				observationInfo.setMetricUsedIRI(metricIRI);
				observationInfo.setObservablePropertyIRI(null);
				observationInfo.setRankingFunctionIRI(rankingFunctionMap.get(metricAcronym));
				observationInfo.setScaleIRI(getScaleIRI(metricIRI));
				observationInfo.setScaleTypeIRI(RAW_SCALE_IRI);
				observationInfo.setSourceDocumentIRI(sourceDocumentIRI);
				observationInfo.setTimestamp(timestamp);
				observationInfo.setUnitOfMeasureIRI(null);
				observationInfo.setValue(metricValue);
				observationInfo.setConfigurationDataList(Collections.emptyList());
				observationInfo.setIssues(Collections.emptyList());
				InstanceCreator.createObservation(rdfModel, observationInfo);
			} else {
				System.err.println(String.format("Error - metric %s (%s) not found.", metricAcronym, metricIRI));
			}
		}
		return rdfModel;
	}
	
	
	public static Map<String, String> getMetricAcronymMap() {
		Map<String, String> acronymMap = new HashMap<>();
		acronymMap.put("POnto", "https://purl.archive.org/oquo#AncestorsPerClassMetric");
		acronymMap.put("RROnto", "https://purl.archive.org/oquo#RelationshipRichnessMetric");
		acronymMap.put("LCOMOnto", "https://purl.archive.org/oquo#LackOfCohesionInMethodsMetric");
		acronymMap.put("INROnto", "https://purl.archive.org/oquo#RelationshipsPerClassMetric");
		acronymMap.put("AROnto", "https://purl.archive.org/oquo#AttributeRichnessMetric");
		acronymMap.put("TMOnto2", "https://purl.archive.org/oquo#Tangledness2Metric");
		acronymMap.put("PROnto", "https://purl.archive.org/oquo#PropertiesRichnessMetric");
		acronymMap.put("WMCOnto2", "https://purl.archive.org/oquo#WeigthMethodPerClass2Metric");
		acronymMap.put("NOMOnto", "https://purl.archive.org/oquo#NumberOfPropertiesMetric");
		acronymMap.put("DITOnto", "https://purl.archive.org/oquo#DepthOfSubsumptionHierarchyMetric");
		acronymMap.put("CBOOnto", "https://purl.archive.org/oquo#CouplingBetweenObjectsMetric");
		acronymMap.put("NACOnto", "https://purl.archive.org/oquo#NumberOfAncestorClassesMetric");
		acronymMap.put("ANOnto", "https://purl.archive.org/oquo#AnnotationRichnessMetric");
		acronymMap.put("WMCOnto", "https://purl.archive.org/oquo#WeigthMethodPerClassMetric");
		acronymMap.put("TMOnto", "https://purl.archive.org/oquo#TanglednessMetric");
		acronymMap.put("NOCOnto", "https://purl.archive.org/oquo#NumberOfChildrenClassesMetric");
		acronymMap.put("CROnto", "https://purl.archive.org/oquo#ClassRichnessMetric");
		acronymMap.put("RFCOnto", "https://purl.archive.org/oquo#ResponseForAClassMetric");
		
		return acronymMap;
	}
	
	public static Map<String, String> getMetricRankingFunctionMap() {
		Map<String, String> rankingFunctionMap = new HashMap<>();
		rankingFunctionMap.put("POnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("RROnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("LCOMOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("INROnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("AROnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("TMOnto2", LOWER_BEST_IRI);
		rankingFunctionMap.put("PROnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("WMCOnto2", LOWER_BEST_IRI);
		rankingFunctionMap.put("NOMOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("DITOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("CBOOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("NACOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("ANOnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("WMCOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("TMOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("NOCOnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("CROnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("RFCOnto", LOWER_BEST_IRI);
		
		return rankingFunctionMap;
	}
	
	private static String getScaleIRI(String metricIRI) {
		return metricIRI + "Scale";
	}
}
