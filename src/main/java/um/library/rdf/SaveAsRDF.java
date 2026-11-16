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
	private static final String OQUO_OQUARE_NS = "https://purl.org/oquo-oquare#";
	private static final String OQUARE_SOFTWARE_AGENT_IRI = OQUO_OQUARE_NS +  "oquare-software-agent";
	private static final String SOFTWARE_AGENT_IRI = Namespaces.PROV_NS + "SoftwareAgent";


	public static void save(Oquare oquareMetrics, File outputFile) throws FileNotFoundException {
		Model rdfModel = getRDFModel(oquareMetrics);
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
				observationInfo.setMetricUsedIRI(metricIRI);
				observationInfo.setRankingFunctionIRI(rankingFunctionMap.get(metricAcronym));
				observationInfo.setScaleIRI(getScaleIRI(metricIRI));
				observationInfo.setScaleTypeIRI(RAW_SCALE_IRI);
				observationInfo.setSourceDocumentIRI(sourceDocumentIRI);
				observationInfo.setTimestamp(timestamp);
				observationInfo.setValue(metricValue);
				observationInfo.setConfigurationDataList(Collections.emptyList());
				observationInfo.setIssues(Collections.emptyList());
				observationInfo.setAgentIRI(OQUARE_SOFTWARE_AGENT_IRI);
				observationInfo.setAgentTypeIRI(SOFTWARE_AGENT_IRI);
				InstanceCreator.createObservation(rdfModel, observationInfo);
			} else {
				System.err.println(String.format("Error - metric %s (%s) not found.", metricAcronym, metricIRI));
			}
		}
		return rdfModel;
	}


	public static Map<String, String> getMetricAcronymMap() {
		Map<String, String> acronymMap = new HashMap<>();

		acronymMap.put("POnto", OQUO_OQUARE_NS + "AncestorsPerClassMetric");
		acronymMap.put("RROnto", OQUO_OQUARE_NS + "RelationshipRichnessMetric");
		acronymMap.put("LCOMOnto", OQUO_OQUARE_NS + "LackOfCohesionInMethodsMetric");
		acronymMap.put("INROnto", OQUO_OQUARE_NS + "RelationshipsPerClassMetric");
		acronymMap.put("AROnto", OQUO_OQUARE_NS + "AttributeRichnessMetric");
		acronymMap.put("TMOnto2", OQUO_OQUARE_NS + "Tangledness2Metric");
		acronymMap.put("PROnto", OQUO_OQUARE_NS + "PropertiesRichnessMetric");
		acronymMap.put("WMCOnto2", OQUO_OQUARE_NS + "WeightMethodPerClass2Metric");
		acronymMap.put("NOMOnto", OQUO_OQUARE_NS + "NumberOfPropertiesMetric");
		acronymMap.put("DITOnto", OQUO_OQUARE_NS + "DepthOfSubsumptionHierarchyMetric");
		acronymMap.put("CBOOnto", OQUO_OQUARE_NS + "CouplingBetweenObjectsMetric");
		acronymMap.put("NACOnto", OQUO_OQUARE_NS + "NumberOfAncestorClassesMetric");
		acronymMap.put("ANOnto", OQUO_OQUARE_NS + "AnnotationRichnessMetric");
		acronymMap.put("WMCOnto", OQUO_OQUARE_NS + "WeightMethodPerClassMetric");
		acronymMap.put("TMOnto", OQUO_OQUARE_NS + "TanglednessMetric");
		acronymMap.put("NOCOnto", OQUO_OQUARE_NS + "NumberOfChildrenClassesMetric");
		acronymMap.put("CROnto", OQUO_OQUARE_NS + "ClassRichnessMetric");
		acronymMap.put("RFCOnto", OQUO_OQUARE_NS + "ResponseForAClassMetric");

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
		rankingFunctionMap.put("NOMOnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("DITOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("CBOOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("NACOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("ANOnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("WMCOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("TMOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("NOCOnto", LOWER_BEST_IRI);
		rankingFunctionMap.put("CROnto", HIGHER_BEST_IRI);
		rankingFunctionMap.put("RFCOnto", HIGHER_BEST_IRI);

		return rankingFunctionMap;
	}

	private static String getScaleIRI(String metricIRI) {
		return metricIRI + "Scale";
	}
}
