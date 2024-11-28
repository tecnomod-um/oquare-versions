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
import org.apache.jena.vocabulary.OWL;

import es.um.dis.tecnomod.oquo.dto.ObservationInfoDTO;
import es.um.dis.tecnomod.oquo.service.InstanceCreator;
import es.um.dis.tecnomod.oquo.utils.Namespaces;
import um.gwt.shared.oquare.model.Oquare;

public class SaveAsRDF {
	private static final String HIGHER_BEST_IRI = Namespaces.QM_NS+ "HigherBest";
	private static final String LOWER_BEST_IRI = Namespaces.QM_NS + "LowerBest";
	private static final String RAW_SCALE_IRI = Namespaces.OQUO_NS + "RawScale";
	
	
	public static void save(Oquare oquareMetrics, File outputFile) throws FileNotFoundException {
		Model rdfModel = getRDFModel(oquareMetrics);
//		ValidationReport report = RDFValidator.validate(rdfModel);
//		if (!report.conforms()) {
//			ShLib.printReport(report);
//		}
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
		
		acronymMap.put("POnto", Namespaces.OQUO_NS + "AncestorsPerClassMetric");
		acronymMap.put("RROnto", Namespaces.OQUO_NS + "RelationshipRichnessMetric");
		acronymMap.put("LCOMOnto", Namespaces.OQUO_NS + "LackOfCohesionInMethodsMetric");
		acronymMap.put("INROnto", Namespaces.OQUO_NS + "RelationshipsPerClassMetric");
		acronymMap.put("AROnto", Namespaces.OQUO_NS + "AttributeRichnessMetric");
		acronymMap.put("TMOnto2", Namespaces.OQUO_NS + "Tangledness2Metric");
		acronymMap.put("PROnto", Namespaces.OQUO_NS + "PropertiesRichnessMetric");
		acronymMap.put("WMCOnto2", Namespaces.OQUO_NS + "WeightMethodPerClass2Metric");
		acronymMap.put("NOMOnto", Namespaces.OQUO_NS + "NumberOfPropertiesMetric");
		acronymMap.put("DITOnto", Namespaces.OQUO_NS + "DepthOfSubsumptionHierarchyMetric");
		acronymMap.put("CBOOnto", Namespaces.OQUO_NS + "CouplingBetweenObjectsMetric");
		acronymMap.put("NACOnto", Namespaces.OQUO_NS + "NumberOfAncestorClassesMetric");
		acronymMap.put("ANOnto", Namespaces.OQUO_NS + "AnnotationRichnessMetric");
		acronymMap.put("WMCOnto", Namespaces.OQUO_NS + "WeightMethodPerClassMetric");
		acronymMap.put("TMOnto", Namespaces.OQUO_NS + "TanglednessMetric");
		acronymMap.put("NOCOnto", Namespaces.OQUO_NS + "NumberOfChildrenClassesMetric");
		acronymMap.put("CROnto", Namespaces.OQUO_NS + "ClassRichnessMetric");
		acronymMap.put("RFCOnto", Namespaces.OQUO_NS + "ResponseForAClassMetric");
		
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
