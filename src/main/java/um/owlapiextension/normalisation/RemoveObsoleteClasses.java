package um.owlapiextension.normalisation;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLEntity;
import org.semanticweb.owlapi.model.OWLOntology;

import um.owlapiextension.OWLApiExtension;

public class RemoveObsoleteClasses implements OWLOntologyNormaliser {
	
	private Boolean includeImportsClosure = null;
	
	public RemoveObsoleteClasses(boolean includeImportsClosure) {
		this.includeImportsClosure = includeImportsClosure;
	}
	
	@Override
	public String normalise(OWLOntology owlOntology) {
		
		Integer originalClasses, finalClasses;
		originalClasses = owlOntology.getClassesInSignature(getIncludeImportsClosure()).size();
		
		// Obtain the ontology classes
		Set<OWLClass> ontologyClasses; 
		ontologyClasses = owlOntology.getClassesInSignature(getIncludeImportsClosure());
		
		// Get the obsolete classes
		List<OWLEntity> obsoleteClasses = new LinkedList<OWLEntity>();
		for ( OWLClass currentOntologyClass : ontologyClasses ) {
			if ( OWLApiExtension.isADeprecatedClass(owlOntology, currentOntologyClass)) {
				obsoleteClasses.add(currentOntologyClass);
			}
		}
		
		// Remove obsolete classes
		OWLApiExtension.removeOWLEntity(owlOntology, obsoleteClasses);
		finalClasses = owlOntology.getClassesInSignature(getIncludeImportsClosure()).size();
		
		String resultInformation = (originalClasses-finalClasses)+" classes removed. Original size: "+originalClasses+", Current size: "+finalClasses;
		return resultInformation;
		
	}

	// GETTERS AND SETTERS
	
	public Boolean getIncludeImportsClosure() {
		return includeImportsClosure;
	}
	
	public void setIncludeImportsClosure(Boolean includeImportsClosure) {
		this.includeImportsClosure = includeImportsClosure;
	}
	
}
