package um.oquare.beans;

import java.io.File;
import java.util.List;

import javax.xml.bind.annotation.XmlRootElement;

import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import oquare.CopyOfOquareMetrics;
import oquare.OquareCharacteristics;
import oquare.modification.OquareCharacteristicsAndSubcharacteristics;
import oquare.owlapi.metrics.performance.PerformanceMetrics;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareBasicMetrics;
import um.gwt.shared.oquare.model.OquareGeneralInformation;
import um.gwt.shared.oquare.model.OquareMetrics;
import um.gwt.shared.oquare.model.OquareModel;
import um.gwt.shared.oquare.model.OquareModelCompatibility;
import um.gwt.shared.oquare.model.OquareModelFunctionalAdequacy;
import um.gwt.shared.oquare.model.OquareModelMaintainability;
import um.gwt.shared.oquare.model.OquareModelOperability;
import um.gwt.shared.oquare.model.OquareModelReliability;
import um.gwt.shared.oquare.model.OquareModelStructural;
import um.gwt.shared.oquare.model.OquareModelTransferability;
import um.gwt.shared.oquare.model.OquarePerformanceInformation;
import um.gwt.shared.oquare.model.OquareScaleConfiguration;
import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

@XmlRootElement
public class OquareGen {

	public static Oquare createObject (OntologyVersionDownloadInformation version, TypeOfProcessing processing, 
			ReasonerType reasonerType, List<String> inferenceType) 
					throws OWLOntologyCreationException, ReasonerException {
			
		um.gwt.shared.oquare.model.Oquare obj = new um.gwt.shared.oquare.model.Oquare();
		
		CopyOfOquareMetrics myMetrics = null;
		oquare.OquareModel model = null;
		OquareCharacteristics characteristics = null;
		OquareCharacteristicsAndSubcharacteristics subcharacteristics = null;

		// OBTAIN THE PATH OF THE ONTOLOGY
		File ontology = new File(version.getLocalPath());
	
		// CALCULATE OQUARE METRICS
		subcharacteristics = new OquareCharacteristicsAndSubcharacteristics(processing, ontology, reasonerType, inferenceType);
		OquareScaleConfiguration oquareScaleConfiguration = OquareScaleConfigurationGen.createObject(subcharacteristics.getScaleConfiguration());
		obj.setOquareScaleConfiguration(oquareScaleConfiguration);
		characteristics = new OquareCharacteristics(subcharacteristics);
		model = new oquare.OquareModel(characteristics);
		myMetrics = model.getCharacteristics().getSubcharacteristics().getMetrics();

		// REGISTER GENERAL INFORMATION
		OquareGeneralInformation oquareGeneralInformation = new OquareGeneralInformation();
		oquareGeneralInformation.setOntologyInformation(version);
		obj.setOquareGeneralInformation(oquareGeneralInformation);
				
		// REGISTER PERFORMANCE INFORMATION
		if ( subcharacteristics.getBasicMetrics() instanceof oquare.modification.OquareBasicMetrics_OwlApi ) {
			// Obtain the performance values
			PerformanceMetrics p = ((oquare.modification.OquareBasicMetrics_OwlApi)subcharacteristics.getBasicMetrics()).getPerformance();
			// Save as a bean
			OquarePerformanceInformation oquarePerformanceInformation = new OquarePerformanceInformation();
			oquarePerformanceInformation.setProcessingType(processing);
			oquarePerformanceInformation.setOquareExecutionTime(p.getOquareExecutionTime());
			oquarePerformanceInformation.setJvmMaxMem(p.getJvmMaxMem());
			oquarePerformanceInformation.setClassesInSignature(p.getClassesInSignature());
			oquarePerformanceInformation.setLeafClassesInSignature(p.getLeafClassesInSignature());
			oquarePerformanceInformation.setClassificationTime(p.getClassificationTime());
			oquarePerformanceInformation.setNeo4GraphBuiltTime(p.getNeo4GraphBuiltTime());
			oquarePerformanceInformation.setPathSearchTime(p.getPathSearchTime());
			obj.setOquarePerformanceInformation(oquarePerformanceInformation);
		}
		else if ( subcharacteristics.getBasicMetrics() instanceof oquare.modification.OquareBasicMetrics_Jena ) {
			// Obtain the performance values
			PerformanceMetrics p = ((oquare.modification.OquareBasicMetrics_Jena)subcharacteristics.getBasicMetrics()).getPerformance();
			// Save as a bean
			OquarePerformanceInformation oquarePerformanceInformation = new OquarePerformanceInformation();
			oquarePerformanceInformation.setProcessingType(processing);
			oquarePerformanceInformation.setOquareExecutionTime(p.getOquareExecutionTime());
			oquarePerformanceInformation.setJvmMaxMem(p.getJvmMaxMem());
			obj.setOquarePerformanceInformation(oquarePerformanceInformation);
			
		}
		
		// REGISTER METAMETRICS
		OquareBasicMetrics oquareBasicMetrics = new OquareBasicMetrics();			
		oquareBasicMetrics.setNumberOfClasses(myMetrics.getNumeroClases());
		oquareBasicMetrics.setNumberOfLeafClasses(myMetrics.getNumeroClasesHoja());
		oquareBasicMetrics.setNumberOfUsagesOfProperties(myMetrics.getNumeroPropiedades());
		oquareBasicMetrics.setSumOfDirectAncestorsOfLeafClasses(myMetrics.getSumaPadresDirectosClasesHoja());		
		oquareBasicMetrics.setSumOfDirectAncestorsOfClasses_Inf(myMetrics.getSumaPadresDirectosClases());
		if ( myMetrics instanceof oquare.modification.CopyOfOquareMetrics ) {
			oquareBasicMetrics.setSumOfDirectAncestorsOfClasses_Ass(((oquare.modification.CopyOfOquareMetrics)myMetrics).getSumaPadreDirectosClasses_Ass());
		}
		oquareBasicMetrics.setSumOfPathLengthsFromLeavesToThing(myMetrics.getSumaCaminosHojaHastaThing());
		oquareBasicMetrics.setNumberOfPaths(myMetrics.getNumeroCaminosTotales());
		oquareBasicMetrics.setNumberOfClassesWithMoreThanOneDirectAncestor_Inf(myMetrics.getNumeroClasesMasDeUnPadreDirecto());
		if ( myMetrics instanceof oquare.modification.CopyOfOquareMetrics ) {
			oquareBasicMetrics.setNumberOfClassesWithMoreThanOneDirectAncestor_Ass(((oquare.modification.CopyOfOquareMetrics)myMetrics).getNumeroClasesMasDeUnPadreDirecto_Ass());
		}
		oquareBasicMetrics.setNumberOfInstances(myMetrics.getNumeroTotalDeInstancias());
		oquareBasicMetrics.setSumOfClassRelationships(myMetrics.getSumaRelacionesClase());
		oquareBasicMetrics.setSumOfThingRelationships(myMetrics.getSumaRelacionesThing());
		oquareBasicMetrics.setSumOfAnnotations(myMetrics.getSumaAnotaciones());
		oquareBasicMetrics.setSumOfAttributes(myMetrics.getSumaAtributos());
		oquareBasicMetrics.setMaxDepth_Inf(myMetrics.getProfundidadMaxima());
		if ( myMetrics instanceof oquare.modification.CopyOfOquareMetrics ) {
			oquareBasicMetrics.setMaxDepth_Ass(((oquare.modification.CopyOfOquareMetrics)myMetrics).getProfundidadMaxima_Ass());
			oquareBasicMetrics.setNumberOfCycles_Ass(((oquare.modification.CopyOfOquareMetrics)myMetrics).getNumberOfCycles_Ass());
			oquareBasicMetrics.setNumberOfCycles_Inf(((oquare.modification.CopyOfOquareMetrics)myMetrics).getNumberOfCycles_Inf());
			oquareBasicMetrics.setSumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Ass(((oquare.modification.CopyOfOquareMetrics)myMetrics).getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Ass());
			oquareBasicMetrics.setSumOfDirectAncestorsOfClassesWithMoreThanOneDirectAncestor_Inf(((oquare.modification.CopyOfOquareMetrics)myMetrics).getSumaPadresDirectosDeClasesConMasDeUnPadreDirecto_Inf());
		}
		obj.setOquareBasicMetrics(oquareBasicMetrics);
			
		// REGISTER OQUARE METRICS
		OquareMetrics oquareMetrics = new OquareMetrics();
		oquareMetrics.setLCOMOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getLCOMOnto());
		oquareMetrics.setWMCOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getWMCOnto());
		oquareMetrics.setDITOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getDITOnto());
		oquareMetrics.setNACOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getNACOnto());
		oquareMetrics.setNOCOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getNOCOnto());
		oquareMetrics.setCBOOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getCBOOnto());
		oquareMetrics.setRFCOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getRFCOnto());
		oquareMetrics.setNOMOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getNOMOnto());
		oquareMetrics.setRROnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getRROnto());
		oquareMetrics.setAROnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getAROnto());
		oquareMetrics.setINROnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getINROnto());
		oquareMetrics.setCROnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getCROnto());
		oquareMetrics.setANOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getANOnto());
		oquareMetrics.setTMOnto(model.getCharacteristics().getSubcharacteristics().getMetrics().getTMOnto());
		// REGISTER OQUARE METRIS
		if ( model.getCharacteristics().getSubcharacteristics().getMetrics() instanceof oquare.modification.CopyOfOquareMetrics ) {
			oquare.modification.CopyOfOquareMetrics modifiedMetrics = (oquare.modification.CopyOfOquareMetrics) model.getCharacteristics().getSubcharacteristics().getMetrics();
			oquareMetrics.setCBOnto2(modifiedMetrics.getCBOnto2());
			oquareMetrics.setPROnto(modifiedMetrics.getPROnto());
			oquareMetrics.setTMOnto2(modifiedMetrics.getTMOnto2());
			oquareMetrics.setPOnto(modifiedMetrics.getPOnto());
			oquareMetrics.setWMCOnto2(modifiedMetrics.getWMCOnto2());
		}
		obj.setOquareMetrics(oquareMetrics);
					
		// REGISTER OQUARE METRICS SCALED
		OquareMetrics oquareMetricsScaled = new OquareMetrics();
		oquareMetricsScaled.setLCOMOnto(subcharacteristics.getScaledLCOMOnto());
		oquareMetricsScaled.setWMCOnto(subcharacteristics.getScaledWMCOnto());
		oquareMetricsScaled.setDITOnto(subcharacteristics.getScaledDITOnto());
		oquareMetricsScaled.setNACOnto(subcharacteristics.getScaledNACOnto());
		oquareMetricsScaled.setNOCOnto(subcharacteristics.getScaledNOCOnto());
		oquareMetricsScaled.setCBOOnto(subcharacteristics.getScaledCBOOnto());
		oquareMetricsScaled.setRFCOnto(subcharacteristics.getScaledRFCOnto());
		oquareMetricsScaled.setNOMOnto(subcharacteristics.getScaledNOMOnto());
		oquareMetricsScaled.setRROnto(subcharacteristics.getScaledRROnto());
		oquareMetricsScaled.setAROnto(subcharacteristics.getScaledAROnto());
		oquareMetricsScaled.setINROnto(subcharacteristics.getScaledINROnto());
		oquareMetricsScaled.setCROnto(subcharacteristics.getScaledCROnto());
		oquareMetricsScaled.setANOnto(subcharacteristics.getScaledANOnto());
		oquareMetricsScaled.setTMOnto(subcharacteristics.getScaledTMOnto());
		if ( model.getCharacteristics().getSubcharacteristics().getMetrics() instanceof oquare.modification.CopyOfOquareMetrics ) {
			oquareMetricsScaled.setCBOnto2(subcharacteristics.getScaledCBOnto2());
			oquareMetricsScaled.setPROnto(subcharacteristics.getScaledPROnto());
			oquareMetricsScaled.setTMOnto2(subcharacteristics.getScaledTMOnto2());
			oquareMetricsScaled.setPOnto(subcharacteristics.getScaledPOnto());
			oquareMetricsScaled.setWMCOnto2(subcharacteristics.getScaledWMCOnto2());
		}
		obj.setOquareMetricsScaled(oquareMetricsScaled);
				
		// REGISTER MODEL, CHARACTERISTICS AND SUBCHARACTERISTICS
		OquareModel oquareModel = new OquareModel();
		oquareModel.setOquareValue(model.getOquareValue());
		OquareModelFunctionalAdequacy functionalAdequancy = new OquareModelFunctionalAdequacy();
		functionalAdequancy.setFunctionalAdequacy(model.getCharacteristics().getFunctionalAdequacy());			
		functionalAdequancy.setReferenceOntology(model.getCharacteristics().getSubcharacteristics().getReferenceOntology());
		functionalAdequancy.setControlledVocabulary(model.getCharacteristics().getSubcharacteristics().getControlledVocabulary());
		functionalAdequancy.setSchemaAndValueReconciliation(model.getCharacteristics().getSubcharacteristics().getSchemaAndValueReconciliation());
		functionalAdequancy.setConsistentSearchAndQuery(model.getCharacteristics().getSubcharacteristics().getConsistentSearchAndQuery());
		functionalAdequancy.setKnowledgeAcquisition(model.getCharacteristics().getSubcharacteristics().getKnowledgeAcquisition());
		functionalAdequancy.setClusteringAndSimilarity(model.getCharacteristics().getSubcharacteristics().getClusteringAndSimilarity());
		functionalAdequancy.setIndexingAndLinking(model.getCharacteristics().getSubcharacteristics().getIndexingAndLinking());
		functionalAdequancy.setResultsRepresentation(model.getCharacteristics().getSubcharacteristics().getResultsRepresentation());
		functionalAdequancy.setTextAnalysis(model.getCharacteristics().getSubcharacteristics().getTextAnalysis());
		functionalAdequancy.setGuidanceAndDecisionTrees(model.getCharacteristics().getSubcharacteristics().getGuidanceAndDecisionTrees());
		functionalAdequancy.setKnowledgeReuse(model.getCharacteristics().getSubcharacteristics().getKnowledgeReuse());
		functionalAdequancy.setInfering(model.getCharacteristics().getSubcharacteristics().getInfering());
		oquareModel.setOquareModelFunctionalAdequacy(functionalAdequancy);
		OquareModelMaintainability maintainability = new OquareModelMaintainability();
		maintainability.setMaintainability(model.getCharacteristics().getMaintainability());
		maintainability.setModularity(model.getCharacteristics().getSubcharacteristics().getModularity());
		maintainability.setReusability(model.getCharacteristics().getSubcharacteristics().getReusability());
		maintainability.setAnalysability(model.getCharacteristics().getSubcharacteristics().getAnalysability());
		maintainability.setChangeability(model.getCharacteristics().getSubcharacteristics().getChangeability());
		maintainability.setModificationStability(model.getCharacteristics().getSubcharacteristics().getModificationStability());
		maintainability.setTesteability(model.getCharacteristics().getSubcharacteristics().getTesteability());
		oquareModel.setOquareModelMaintainability(maintainability);
		OquareModelReliability reliability = new OquareModelReliability();
		reliability.setReliability(model.getCharacteristics().getReliability());
		reliability.setRecoverability(model.getCharacteristics().getReliability());
		reliability.setRecoverability(model.getCharacteristics().getSubcharacteristics().getRecoverability());
		reliability.setAvailability(model.getCharacteristics().getSubcharacteristics().getAvailability());
		oquareModel.setOquareModelReliability(reliability);
		OquareModelOperability operability = new OquareModelOperability();
		operability.setOperability(model.getCharacteristics().getOperability());
		operability.setLerneability(model.getCharacteristics().getSubcharacteristics().getLerneability());
		oquareModel.setOquareModelOperability(operability);
		OquareModelStructural structural = new OquareModelStructural();
		structural.setStructural(model.getCharacteristics().getStructural());
		structural.setFormalisation(model.getCharacteristics().getSubcharacteristics().getFormalisation());
		structural.setFormalRelationSupport(model.getCharacteristics().getSubcharacteristics().getFormalRelationSupport());
		structural.setCohesion(model.getCharacteristics().getSubcharacteristics().getCohesion());
		structural.setConsistency(model.getCharacteristics().getSubcharacteristics().getConsistency());
		structural.setRedundancy(model.getCharacteristics().getSubcharacteristics().getRedundancy());
		structural.setTagledness(model.getCharacteristics().getSubcharacteristics().getTagledness());
		oquareModel.setOquareModelStructural(structural);
		OquareModelTransferability transferability = new OquareModelTransferability();
		transferability.setTransferability(model.getCharacteristics().getTransferability());
		transferability.setAdaptability(model.getCharacteristics().getSubcharacteristics().getAdaptability());
		oquareModel.setOquareModelTransferability(transferability);
		OquareModelCompatibility compatibility = new OquareModelCompatibility();
		compatibility.setCompatibility(model.getCharacteristics().getCompatibility());
		compatibility.setReplaceability(model.getCharacteristics().getSubcharacteristics().getReplaceability());
		oquareModel.setOquareModelCompatibility(compatibility);
		obj.setOquareModel(oquareModel);
		
		return obj;
		
	}

}
