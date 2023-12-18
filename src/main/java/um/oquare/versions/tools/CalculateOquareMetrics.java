package um.oquare.versions.tools;

import java.util.List;

import org.semanticweb.owlapi.model.OWLOntologyCreationException;

import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.TypeOfProcessing;
import um.oquare.beans.OquareGen;
import um.owlapiextension.reasoning.MyReasonerFactory.ReasonerType;
import um.owlapiextension.reasoning.ReasonerException;

public class CalculateOquareMetrics {

	public static Oquare getOquareMetrics(OntologyVersionDownloadInformation version, TypeOfProcessing processing, 
			ReasonerType reasonerType, List<String> inferenceType) 
					throws OWLOntologyCreationException, ReasonerException {
		Oquare oquareMetrics = OquareGen.createObject(version, processing, reasonerType, inferenceType);
		return oquareMetrics;
	}

}
