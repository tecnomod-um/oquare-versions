package um.gwt.shared.oquare.model;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class OquareModelFunctionalAdequacy implements Serializable {

	private static final long serialVersionUID = -2762098138486850124L;

	private Double FunctionalAdequacy;

	private Double ReferenceOntology;
	private Double ControlledVocabulary;
	private Double SchemaAndValueReconciliation;
	private Double ConsistentSearchAndQuery;
	private Double KnowledgeAcquisition;
	private Double ClusteringAndSimilarity;
	private Double IndexingAndLinking;
	private Double ResultsRepresentation;
	private Double TextAnalysis;
	private Double GuidanceAndDecisionTrees;
	private Double KnowledgeReuse;
	private Double Infering;

	public OquareModelFunctionalAdequacy() {

	}

	// GETTERS AND SETTERS

	@XmlAttribute
	public Double getFunctionalAdequacy() {
		return FunctionalAdequacy;
	}

	public void setFunctionalAdequacy(Double functionalAdequacy) {
		FunctionalAdequacy = functionalAdequacy;
	}

	@XmlElement
	public Double getReferenceOntology() {
		return ReferenceOntology;
	}

	public void setReferenceOntology(Double referenceOntology) {
		ReferenceOntology = referenceOntology;
	}

	@XmlElement
	public Double getControlledVocabulary() {
		return ControlledVocabulary;
	}

	public void setControlledVocabulary(Double controlledVocabulary) {
		ControlledVocabulary = controlledVocabulary;
	}

	@XmlElement
	public Double getSchemaAndValueReconciliation() {
		return SchemaAndValueReconciliation;
	}

	public void setSchemaAndValueReconciliation(
			Double schemaAndValueReconciliation) {
		SchemaAndValueReconciliation = schemaAndValueReconciliation;
	}

	@XmlElement
	public Double getConsistentSearchAndQuery() {
		return ConsistentSearchAndQuery;
	}

	public void setConsistentSearchAndQuery(Double consistentSearchAndQuery) {
		ConsistentSearchAndQuery = consistentSearchAndQuery;
	}

	@XmlElement
	public Double getKnowledgeAcquisition() {
		return KnowledgeAcquisition;
	}

	public void setKnowledgeAcquisition(Double knowledgeAcquisition) {
		KnowledgeAcquisition = knowledgeAcquisition;
	}

	@XmlElement
	public Double getClusteringAndSimilarity() {
		return ClusteringAndSimilarity;
	}

	public void setClusteringAndSimilarity(Double clusteringAndSimilarity) {
		ClusteringAndSimilarity = clusteringAndSimilarity;
	}

	@XmlElement
	public Double getIndexingAndLinking() {
		return IndexingAndLinking;
	}

	public void setIndexingAndLinking(Double indexingAndLinking) {
		IndexingAndLinking = indexingAndLinking;
	}

	@XmlElement
	public Double getResultsRepresentation() {
		return ResultsRepresentation;
	}

	public void setResultsRepresentation(Double resultsRepresentation) {
		ResultsRepresentation = resultsRepresentation;
	}

	@XmlElement
	public Double getTextAnalysis() {
		return TextAnalysis;
	}

	public void setTextAnalysis(Double textAnalysis) {
		TextAnalysis = textAnalysis;
	}

	@XmlElement
	public Double getGuidanceAndDecisionTrees() {
		return GuidanceAndDecisionTrees;
	}

	public void setGuidanceAndDecisionTrees(Double guidanceAndDecisionTrees) {
		GuidanceAndDecisionTrees = guidanceAndDecisionTrees;
	}

	@XmlElement
	public Double getKnowledgeReuse() {
		return KnowledgeReuse;
	}

	public void setKnowledgeReuse(Double knowledgeReuse) {
		KnowledgeReuse = knowledgeReuse;
	}

	@XmlElement
	public Double getInfering() {
		return Infering;
	}

	public void setInfering(Double infering) {
		Infering = infering;
	}

}
