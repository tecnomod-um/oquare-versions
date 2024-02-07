package um.library.rdf;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;

import um.gwt.shared.oquare.model.Oquare;

public class SaveAsRDF {
	public static final String OQUO_NS = "https://purl.archive.org/oquo#";
	public static final String PROV_NS = "http://www.w3.org/ns/prov#";
	
	public static void save(Oquare oquareMetrics, File outputFile) throws FileNotFoundException {
		Model rdfModel = getRDFModel(oquareMetrics);
		rdfModel.write(new FileOutputStream(outputFile), "N-TRIPLES");
	}

	private static Model getRDFModel(Oquare oquareMetrics) {
		Map<String, String> acronymMap = getMetricAcronymMap();
		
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
				createObservation(rdfModel, sourceDocumentIRI, featureOfInterestIRI, OWL.Ontology.getURI(), null, metricIRI, null, null, metricValue, timestamp);
			} else {
				System.err.println(String.format("Error - metric %s (%s) not found.", metricAcronym, metricIRI));
			}
		}
		return rdfModel;
	}
	
	public static void createObservation(Model rdfModel, String sourceDocumentIRI, String featureOfInterestIRI,
			String featureOfInterestTypeIRI, String observablePropertyIRI, String metricUsedIRI, String instrumentIRI, String unitIRI, Object value, Calendar timestamp) {
		/* Evaluation and evaluationSubject */
		String evaluationIRI = OQUO_NS + UUID.randomUUID().toString();
		Resource evaluationSubject = rdfModel.createResource(featureOfInterestIRI, rdfModel.createResource("http://purl.org/net/EvaluationResult#EvaluationSubject"));
		Resource evaluation = rdfModel.createResource(evaluationIRI, rdfModel.createResource("http://purl.org/net/EvaluationResult#Evaluation"));
		Property evaluatedSubject = rdfModel.createProperty("http://purl.org/net/EvaluationResult#evaluatedSubject");
		rdfModel.add(evaluation, evaluatedSubject, evaluationSubject);
		Resource featureOfInterestType = rdfModel.createResource(featureOfInterestTypeIRI);
		rdfModel.add(evaluationSubject, RDF.type, featureOfInterestType);
		
		/* Instant */
		String instantIRI = OQUO_NS + UUID.randomUUID().toString();
		Resource instant = rdfModel.createResource(instantIRI, rdfModel.createResource("http://www.w3.org/2006/time#Instant"));
		Property inTime = rdfModel.createProperty("http://www.w3.org/2006/time#inXSDDateTime");
		rdfModel.add(instant, inTime, rdfModel.createTypedLiteral(timestamp));
		
		/* Evaluation and instant */
		Property performedOn = rdfModel.createProperty("http://purl.org/net/EvaluationResult#performedOn");
		rdfModel.add(evaluation, performedOn, instant);
		
		/* Evaluation and EvaluationData. We used this to store the source ontology IRI */
		if (sourceDocumentIRI != null) {
			Resource evaluationData = rdfModel.createResource(sourceDocumentIRI, OWL.Ontology);
			rdfModel.add(evaluationData, RDF.type, rdfModel.createResource("http://purl.org/net/EvaluationResult#EvaluationData"));
			Property inputData = rdfModel.createProperty("http://purl.org/net/EvaluationResult#inputData");
			rdfModel.add(evaluation, inputData, evaluationData);
		}
		
		/* Quality value */
		String qualityValueIRI = OQUO_NS + UUID.randomUUID().toString();
		Resource qualityValue = rdfModel.createResource(qualityValueIRI, rdfModel.createResource("http://purl.org/net/EvaluationResult#QualityValue"));
		Property hasLiteralValue = rdfModel.createProperty("http://purl.org/net/EvaluationResult#hasLiteralValue");
		rdfModel.add(qualityValue, hasLiteralValue, rdfModel.createTypedLiteral(value));
		
		/* Quality value and evaluation*/
		Property obtainedFrom = rdfModel.createProperty("http://purl.org/net/EvaluationResult#obtainedFrom");
		Property producedQualityValue = rdfModel.createProperty("http://purl.org/net/EvaluationResult#producedQualityValue");
		rdfModel.add(qualityValue, obtainedFrom, evaluation);
		rdfModel.add(evaluation, producedQualityValue, qualityValue);
		
		/* Quality value and quality measure */
		Resource qualityMeasure = rdfModel.createResource(metricUsedIRI, rdfModel.createResource("http://purl.org/net/QualityModel#QualityMeasure"));
		Property forMeasure = rdfModel.createProperty("http://purl.org/net/EvaluationResult#forMeasure");
		rdfModel.add(qualityValue, forMeasure, qualityMeasure);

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
		acronymMap.put("WMCOnto2", "https://purl.archive.org/oquo#WeigthMethodPerClassMetric2");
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
}
