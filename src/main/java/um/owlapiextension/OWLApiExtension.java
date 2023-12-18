/*******************************************************************************
 * Copyright (c) 2013 M. Quesada.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the GNU Lesser Public License v2.1
 * which accompanies this distribution, and is available at
 * http://www.gnu.org/licenses/old-licenses/gpl-2.0.html
 * 
 * Contributors:
 *     M. Quesada - initial API and implementation
 ******************************************************************************/
package um.owlapiextension;

import java.io.File;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.apache.commons.validator.routines.UrlValidator;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.AddAxiom;
import org.semanticweb.owlapi.model.AxiomType;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLAnnotation;
import org.semanticweb.owlapi.model.OWLAnnotationProperty;
import org.semanticweb.owlapi.model.OWLAxiom;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLDataFactory;
import org.semanticweb.owlapi.model.OWLEntity;
import org.semanticweb.owlapi.model.OWLLiteral;
import org.semanticweb.owlapi.model.OWLOntology;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.model.OWLOntologyManager;
import org.semanticweb.owlapi.model.OWLOntologyStorageException;
import org.semanticweb.owlapi.model.RemoveAxiom;
import org.semanticweb.owlapi.model.RemoveOntologyAnnotation;
import org.semanticweb.owlapi.reasoner.OWLReasoner;
import org.semanticweb.owlapi.util.OWLEntityRemover;
import org.semanticweb.owlapi.util.SimpleIRIMapper;
import org.semanticweb.owlapi.vocab.OWLRDFVocabulary;

import uk.ac.manchester.cs.owl.owlapi.OWLClassImpl;
import um.owlapiextension.xmls.IRIMapperParameters;

/**
 * This class extends functionality not available directly in the OWL API.
 * 
 * @author M. Quesada
 *
 */
public class OWLApiExtension {
    
	
	/**
	 * Get the OWLClass object from a string that contains the IRI of the class.
	 * 
	 * @param owlOntology Ontology that contain the class
	 * @param classIRI String with the IRI of the class
	 * 
	 * @return OWLClass of the classIRI input
	 */
    public static OWLClass getOWLClassIRIObject ( OWLOntology owlOntology, String classIRI ) {
        
    	// OLD NAME... getClassFromIRI
    	
    	OWLDataFactory factory = owlOntology.getOWLOntologyManager().getOWLDataFactory();
        OWLClass classConcept = factory.getOWLClass(IRI.create(classIRI));
        return classConcept;
        
    }
    
    /**
     * Return the class object if the classIRI is a class of the ontology, or null if it is not.
     * 
     * @param owlOntology Ontology that might contain the class
     * @param classIRI IRI of the class that is queried
     * @param checkExistencyTargetOntology Check if the loaded class exists in the target ontology
     * 
     * @return The object with the class of null if it does not exist
     */
    public static OWLClass getOWLClass (OWLOntology owlOntology, String classIRI, boolean checkExistencyTargetOntology) {
    	
    	if ( classIRI.compareToIgnoreCase("owl:Thing") == 0 ) {
    		return owlOntology.getOWLOntologyManager().getOWLDataFactory().getOWLThing();
    	}
    	else {
    		OWLClass owlClass =  getOWLClassIRIObject(owlOntology, classIRI);
    		// Check if the class exists in the ontology...
    		if ( checkExistencyTargetOntology ) {
    			for (OWLClass currentClass : owlOntology.getClassesInSignature()) {
    				if ( owlClass == currentClass ) return currentClass;
    			}
        		return null;
    		}
    		else {
    			return owlClass;
    		}
    	}
    	
    }
    
    /**
     * Given a set of classes both asserted and inferred, this method returns those classes that are asserted.
     * 
     * @param setClassExpresions
     * 
     * @return Input set reduced to the asserted classes
     */
    public static Collection<OWLClass> reduceSetOfClassesToAssertedClasses ( Collection<OWLClassExpression> setClassExpresions ) {
        
    	// OLD NAME... getReduceToAssertedAxioms
    	
        HashSet<OWLClass> result = new HashSet<OWLClass>();
        for ( OWLClassExpression currentClassExpression : setClassExpresions ) {
            if ( ( OWLClassImpl.class.isInstance(currentClassExpression ) ) ) {
                result.add((OWLClass) currentClassExpression);
            }
        }
        
        return result;
        
    }
    
    /**
     * Check if the input class soruceClass has ancestor the class ascentorClass as an ancestor. This method just considers asserted classes, not inferred.
     * 
     * @param owlOntology Ontology where the classes are
     * @param sourceClass Class that must to be the descendant
     * @param ancestorClass Class that must to be the ancestor
     * 
     * @return If sourceClass is a descendant of ancestorClass
     */
    public static boolean isAnAncestor(OWLOntology owlOntology, OWLClass sourceClass, OWLClass ancestorClass) {
    	// Initialize the set of the search...
    	HashSet<OWLClass> closeNodesSet = new HashSet<OWLClass>();
    	HashSet<OWLClass> openNodesSet  = new HashSet<OWLClass>();    	
    	// Set sourceClass as an close node...
    	closeNodesSet.add(sourceClass);
    	return isAnAncestor_Rec(closeNodesSet, openNodesSet, owlOntology, ancestorClass);
    }

    public static boolean isAnAncestor(OWLReasoner owlReasoner, OWLOntology owlOntology, OWLClass sourceClass, OWLClass ancestorClass) {
    	Set<OWLClass> owlClasses = owlReasoner.getSuperClasses(sourceClass, true).getFlattened();
    	for ( OWLClass currentClass : owlClasses ) {
    		if ( currentClass == ancestorClass ) {
    			return true;
    		}
    	}
    	return false;
    }
    
    /**
     * Recursive algorithm of the method isAnAncestor. This algorithm covers all the paths in a graph starting from the sourceClass node and return if any of the nodes in the paths are the ancestorClass. 
     * 
     * @param closeNodeSet Set that contain nodes to expand in the algorithm
     * @param openNodesSet Set with the expanded nodes, that avoid to follow infinite paths 
     * @param owlOntology Ontology where the classes are
     * @param ancestorClass that must to be the ancestor
     * 
     * @return If any of the nodes in closeNodesSet is a descendant of ancestorClass
     */
    private static boolean isAnAncestor_Rec (HashSet<OWLClass> closeNodesSet, HashSet<OWLClass> openNodesSet, OWLOntology owlOntology, OWLClass ancestorClass) {

        // BASE CASE: if the set of close nodes is empty the algorithm finishes
        if ( closeNodesSet.isEmpty() ) return false;
        
        // RECURSIVE CASE: continue the search expanding a close node if it was not expended previously
        OWLClass owlCurrentNode = closeNodesSet.iterator().next();
        closeNodesSet.remove(owlCurrentNode);
        if ( openNodesSet.contains(owlCurrentNode) ) {
            return isAnAncestor_Rec(closeNodesSet, openNodesSet, owlOntology, ancestorClass);
        }
        // Register current node as opened
        openNodesSet.add(owlCurrentNode);
        if ( ancestorClass.getIRI().toURI().toString().compareTo(owlCurrentNode.getIRI().toURI().toString()) == 0 ) { return true; } 
        // We expand the node, adding ancestors to the set of nodes to expand...
		// OWL API 4.0.2
        // Collection<OWLClassExpression> listaExtensiones = EntitySearcher.getSuperClasses(owlCurrentNode, owlOntology);
        // OWL API 3.4.3
        Collection<OWLClassExpression> listaExtensiones = owlCurrentNode.getSuperClasses(owlOntology);
        closeNodesSet.addAll(reduceSetOfClassesToAssertedClasses(listaExtensiones));
        return isAnAncestor_Rec(closeNodesSet, openNodesSet, owlOntology, ancestorClass);
        
    }
    
    /**
     * Return a set with all the asserted classes that are in the path from sourceClass (including this class into results) to the Thing node navigating through the ancestors. 
     * 
     * @param owlOntology Ontology where the classes are
     * @param sourceClass Initial class from the path until Thing starts
     * 
     * @return A set with all the asserted classes from sourceClass to Thing node
     */
    public static HashSet<OWLClass> getAssertedNodesUntilThing ( OWLOntology owlOntology, OWLClass sourceClass ) {
        
    	// Define the object with the set of nodes until the Thing node
    	HashSet<OWLClass> nodesUntilThing = new HashSet<OWLClass>();
        
        // Create a set of nodes to expand...
    	HashSet<OWLClass> nodesToExpand = new HashSet<OWLClass>();
    	nodesToExpand.add(sourceClass);
    	
    	// Cover all the nodes ancestor of the source nodes until arrives to the Thing
    	while ( ! nodesToExpand.isEmpty() ) {
    		Iterator<OWLClass> it = nodesToExpand.iterator();
    		OWLClass currentNode = it.next();
    		it.remove();
    		if ( isAnAssertedClass(currentNode) ) {
    			nodesUntilThing.add(currentNode);    			
    			// Expansion of the node obtaining the ancestors...
    			// OWL API 4.0.2
    			//nodesToExpand.addAll(reduceSetOfClassesToAssertedClasses(EntitySearcher.getSuperClasses(currentNode, owlOntology)));
    			// OWL API 3.4.3
    			nodesToExpand.addAll(reduceSetOfClassesToAssertedClasses(currentNode.getSuperClasses(owlOntology)));
    		}    		
    	}
    	
        return nodesUntilThing;
    
    }
 
    /**
     * Return if a class sourceClass is obsolete in the ontology
     * 
     * @param owlOntology Ontology where the classes are
     * @param sourceClass Class to check if is deprecated
     * 
     * @return True if the class sourceClass is deprecated
     * 
     */
    public static boolean isADeprecatedClass (OWLOntology owlOntology, OWLClass sourceClass ) {
        
        OWLAnnotationProperty propObsoleteClass = owlOntology.getOWLOntologyManager().getOWLDataFactory().getOWLAnnotationProperty(OWLRDFVocabulary.OWL_DEPRECATED.getIRI());
		// OWL API 4.0.2
        // if ( ! EntitySearcher.getAnnotations(sourceClass, owlOntology, propObsoleteClass).isEmpty() ) { 
        // OWL API 3.4.3
        if ( ! sourceClass.getAnnotations(owlOntology, propObsoleteClass).isEmpty() ) {
            return true;
        }
        return false;
        
    }
    
    /**
     * Return if a class is asserted
     * 
     * @param owlClassExpression Expression of the class to check if it is asserted
     * 
     * @return True if the class is asserted in the ontology
     */
    public static boolean isAnAssertedClass (OWLClassExpression owlClassExpression) {
    	
    	return OWLClassImpl.class.isInstance(owlClassExpression);
    	
    }
    
    /**
     * Add an annotation in a class of an ontology. The annotation must be specified as a string and the language of that string.
     * 
     * @param owlOntology Ontology which the class remains
     * @param owlClass Class where we will include the annotation
     * @param owlAnnoProp Type of annotation: factory.{getRDFComment, getRDFSIsDefinedBy, getRDFSLabel, getRDFSSeeAlso}. This field depends on the OWLApi library.
     * @param strAnnotation String with the annotation of the class
     * @param langAnnotation Language in which the annotation is defined
     * 
     * @return Axioms that represents the annotation in the ontology
     */
    public static OWLAxiom addAnnotation (OWLOntology owlOntology, OWLClass owlClass, OWLAnnotationProperty owlAnnoProp, String strAnnotation, String langAnnotation) {
    
    	OWLOntologyManager manager = owlOntology.getOWLOntologyManager();
        OWLDataFactory factory = manager.getOWLDataFactory();
        
        // We create the annotation
        OWLAnnotation commentAnno = factory.getOWLAnnotation(
        		owlAnnoProp,
        		factory.getOWLLiteral(strAnnotation, langAnnotation));
        
        // We create the annotation axiom
        OWLAxiom ax = factory.getOWLAnnotationAssertionAxiom(owlClass.getIRI(), commentAnno);
        
        // We apply the changes to the ontology...
        manager.applyChange(new AddAxiom(owlOntology, ax));
        
        // Return the axiom that contains the annotation
        return ax;
        
    }
    
    /**
     * Return a list with the annotations of type owlAnnoProp that are OWLLiteral
     * 
     * @param owlOntology Ontology which the class remains
     * @param owlClass Class where we will include the annotation
     * @param owlAnnoProp Type of annotation: : factory.{getRDFComment, getRDFSIsDefinedBy, getRDFSLabel, getRDFSSeeAlso}. This field depends on the OWLApi library.
     * 
     * @return List with the annotations with the type specified by the parameter owlAnnoProp that are OWLLiteral
     */
    public static List<OWLLiteral> getOWLLiteralAnnotations ( OWLOntology owlOntology, OWLClass owlClass, OWLAnnotationProperty owlAnnoProp) {
    	
    	LinkedList<OWLLiteral> result = new LinkedList<OWLLiteral>();
    	
    	// Extract those annotations that are instance of the OWLLiteral
    	// OWL API 4.0.2
    	//Collection<OWLAnnotation> owlAnnotationSet = EntitySearcher.getAnnotations(owlClass, owlOntology, owlAnnoProp);
    	// OWL API 3.4.3
    	Collection<OWLAnnotation> owlAnnotationSet = owlClass.getAnnotations(owlOntology, owlAnnoProp);
    	for ( OWLAnnotation currentOwlAnnotation : owlAnnotationSet ) {
    		if (currentOwlAnnotation.getValue() instanceof OWLLiteral) {
                result.add((OWLLiteral) currentOwlAnnotation.getValue()) ;
    		}
    	}
    	
    	return result;
    	
    }
    
    /**
     * Check if the format of the path of the ontology is an URL (if it starts with HTTP://) or a local file (other cases) and load it returning the OWLOntology object.
     * 
     * @param pathOfTheOntology Path of the ontology, can be an URL of a local file
     * 
     * @return OWLOntology object with the ontology loaded
     * @throws OWLOntologyCreationException 
     */
    public static OWLOntology loadOWLOntology ( String pathOfTheOntology ) throws OWLOntologyCreationException {
    
    	// Create the manager and return the object with the ontology
    	OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
    	return OWLApiExtension.loadOWLOntology(manager, pathOfTheOntology);
    	
    }

    /**
     * Load an ontology but defining mapping with IRIs when local imports are done. Moreover, check if the path is an URL of Local file.
     * 
     * @param pathOfTheOntology Path of the ontology, can be an URL of a local file 
     * @param iriMappersParameters Pair of association URI, local file to the imports.
     * @return OWLOntology object with the ontology loaded
     * @throws OWLOntologyCreationException
     */
    public static OWLOntology loadOWLOntology ( String pathOfTheOntology, IRIMapperParameters iriMappersParameters ) throws OWLOntologyCreationException {
    	
    	if ( iriMappersParameters == null ) {
    		return OWLApiExtension.loadOWLOntology(pathOfTheOntology);
    	}
    	
    	// Create the manager and set the mapping between the URIs...
    	OWLOntologyManager manager = OWLManager.createOWLOntologyManager();
    	for ( List<String> currentMapper : iriMappersParameters ) {
			File fileBase = new File(currentMapper.get(0));
			String iriMapperStr = currentMapper.get(1);
			SimpleIRIMapper iriMapper =  new SimpleIRIMapper(IRI.create(iriMapperStr), IRI.create(fileBase));
			manager.addIRIMapper(iriMapper);    				
		}
    	
    	return loadOWLOntology(manager, pathOfTheOntology);
    	
    }
    
    /**
     * Accept a manager previously created. This let include previously IRI mappings when local ontologies are imported and they are stored in the local filesystem. Morevoer, this routine checks if the format of the path of the ontology is an URL (if it starts with HTTP://) or a local file (other cases) and load it returning the OWLOntology object.
     *
     * @param manager Manager previously create (can include features such as IRI mappings)
     * @param pathOfTheOntology Path of the ontology, can be an URL of a local file
     * 
     * @return OWLOntology object with the ontology loaded
     * @throws OWLOntologyCreationException 
     */
    private static OWLOntology loadOWLOntology ( OWLOntologyManager manager, String pathOfTheOntology ) throws OWLOntologyCreationException {

    	UrlValidator urlValidator = new UrlValidator();
    	
    	// Create the manager and the object with the ontology
    	OWLOntology owlOntology = null;

    	// Load the ontology
    	if (urlValidator.isValid(pathOfTheOntology) ) {
    		IRI iri = IRI.create(pathOfTheOntology);
            owlOntology = manager.loadOntologyFromOntologyDocument(iri);
    	}
    	else {
    		File file = new File(pathOfTheOntology);
            owlOntology = manager.loadOntologyFromOntologyDocument(file);
    	}
    	
    	return owlOntology;
    	
    }
    
    
    
    public static HashMap<String, Integer> targetOntology_getTotalLabelsOfClassesDistributionNoDeprecated ( OWLOntology ontology ) {
        
        // Cramos el mapa de lenguajes...
        HashMap<String, Integer> mapLanguajes = new HashMap<String, Integer>();
        
        // Cogemos las labels
        Set<OWLClass> owlClasses = ontology.getClassesInSignature();
        for ( OWLClass currentClass : owlClasses ) {
            if ( ! isADeprecatedClass(ontology, currentClass) ) {
                Collection<OWLAnnotation> setAnnotations = getLabelsOfAClass(ontology, currentClass);
                for ( OWLAnnotation currentLabel : setAnnotations ) {
                    
                    OWLLiteral currentLabelLiteral = (OWLLiteral) currentLabel.getValue();
                    
                    // Set the language...
                    String currentLanguage = currentLabelLiteral.getLang();
                    if ( ( currentLanguage.trim().length() == 0 ) || ( currentLanguage == null ) ) currentLanguage = "NoDefined";
                    
                    // Actualizamos el mapa de lenguajes...
                    if ( ! mapLanguajes.containsKey(currentLanguage)) {
                        mapLanguajes.put(currentLanguage, new Integer(0));
                    }
                  
                    Integer integer = mapLanguajes.get(currentLanguage);
                    mapLanguajes.put(currentLanguage, integer+1);
                    
                }
                
            }
        }
       
        return mapLanguajes;
        
    }
                
    public static Integer targetOntology_getcountClasses ( OWLOntology ontology ) {
        
        return ontology.getClassesInSignature().size();
        
    }
    
    public static Integer wholeOntology_getcountClasses ( OWLOntology ontology ) {
        
        return ontology.getClassesInSignature(true).size();
        
    }
    
    public static Integer targetOntology_getCountIndividual ( OWLOntology ontology ) {
        
        return ontology.getIndividualsInSignature().size();
        
    }
    
    public static Integer wholeOntology_getCountIndividual ( OWLOntology ontology ) {
        
        return ontology.getIndividualsInSignature(true).size();
        
    }
    
    public static Integer targetOntology_getcountObjectProperties ( OWLOntology ontology ) {
        
        return ontology.getObjectPropertiesInSignature().size();
        
    }
    
    public static Integer wholeOntology_getcountObjectProperties ( OWLOntology ontology ) {
        
        return ontology.getObjectPropertiesInSignature(true).size();
        
    }
    
    public static Integer targetOntology_getCountDataProperties (OWLOntology ontology ) {
        
        return ontology.getDataPropertiesInSignature().size();
        
    }
    
    public static Integer wholeOntology_getCountDataProperties (OWLOntology ontology ) {
        
        return ontology.getDataPropertiesInSignature(true).size();
        
    }
    
    
    public static HashMap<String, Integer> targetOntology_getTotalAxiomDistribution ( OWLOntology ontology ) {
        
        HashMap<String, Integer> result = new HashMap<String, Integer>();
        
        Set<OWLAxiom> axioms = ontology.getAxioms();
        for ( OWLAxiom currentAxiom : axioms ) {
            
            Integer currentCount = result.get(currentAxiom.getAxiomType().toString());
            if ( currentCount == null ) {
                currentCount = new Integer(0);
                
            }
            result.put(currentAxiom.getAxiomType().toString(), currentCount+1);
            
        }
        
        return result;
        
    }
    
    public static Integer targetOntology_getTotalAnnotationAxiomCount ( OWLOntology ontology ) {
        
        Set<OWLAxiom> axioms = ontology.getAxioms();
        for ( OWLAxiom currentAxiom : axioms ) {
            System.out.println(currentAxiom.getAxiomType().toString());
        }
        
        
        System.out.println(ontology.getAxiomCount(AxiomType.ANNOTATION_ASSERTION));
        System.out.println(ontology.getAxiomCount(AxiomType.ANNOTATION_PROPERTY_DOMAIN));
        System.out.println(ontology.getAxiomCount(AxiomType.ANNOTATION_PROPERTY_RANGE));
                
        return ontology.getAxiomCount(AxiomType.ANNOTATION_ASSERTION) + 
                ontology.getAxiomCount(AxiomType.ANNOTATION_PROPERTY_DOMAIN) + 
                ontology.getAxiomCount(AxiomType.ANNOTATION_PROPERTY_RANGE);
        
    }
    
    public static Double percentageTargetOntologyClasses ( OWLOntology ontology ) {
        
        Double targetOntologyClasses = Double.valueOf(ontology.getClassesInSignature().size());
        Double fullOntologyclasses = Double.valueOf(ontology.getClassesInSignature(true).size());
        
        return ((targetOntologyClasses*100)/fullOntologyclasses);
        
        
    }
    
    public static Set<OWLClass> getFirstLevelNodesNoDeprecated (OWLOntology ontology ) {
        
        HashSet<OWLClass> result = new HashSet<OWLClass>();
        HashSet<OWLClass> eqCandidates = new HashSet<OWLClass>();
        
        Set<OWLClass> owlClasses = ontology.getClassesInSignature();
        for ( OWLClass currentClass : owlClasses ) {
            if ( ( ! isADeprecatedClass(ontology, currentClass) ) 
            		&& (OWLClassImpl.class.isInstance(currentClass)) ) {
            	// Si no tienes padres y no eres el thing...
            	// OWL API 4.0.2
                //if ( ( EntitySearcher.getSuperClasses(currentClass, ontology).size() == 0 )
            	// OWL API 3.4.3
            	if ( ( currentClass.getSuperClasses(ontology).size() == 0 )
                		&& ! ( currentClass.isOWLThing() ) ) {
                	// Real classes in the level...
                	// OWL API 4.0.2
                	//if ( EntitySearcher.getEquivalentClasses(currentClass, ontology).size() == 0 ) {
            		// OWL API 3.4.3
            		if ( currentClass.getEquivalentClasses(ontology).size() == 0 ) {
                		result.add(currentClass);
                	}
                	// Equivalent classes candidates...
                	else {
                		eqCandidates.add(currentClass);
                	}
                }
            }
        }
        
        return OWLApiExtension.filter_RemoveEquivalentClassNoSiblings(ontology, result, eqCandidates);
        
    }
    
    public static Set<OWLClassExpression> getNodesInLevel_SinRazonar (OWLOntology o, Integer level ) {
    	
    	if ( level < 1 ) {
    		throw new IllegalArgumentException("The level of the nodes must be greater or equal to 1");
    	}
    	    	
    	// Iterate over the others...
    	Set<OWLClassExpression> closeNodes = new HashSet<OWLClassExpression>(getFirstLevelNodesNoDeprecated(o)); 
		Set<OWLClassExpression> open_Nodes = new HashSet<OWLClassExpression>();
    	for ( int i = 2; i <= level; i++ ) {
    	
    		Set<OWLClassExpression> nextLevelNodes = new HashSet<OWLClassExpression>();
    		
    		Iterator<OWLClassExpression> itCurrentClass = closeNodes.iterator();
    		while (itCurrentClass.hasNext() ) {
    			
    			OWLClassExpression currentClass = itCurrentClass.next();
    			itCurrentClass.remove();
    			
    			if ( ! open_Nodes.contains(currentClass) ) {
    				
    				// Expandimios el nodo...
    				if ( currentClass instanceof OWLClass ) {
    					// OWL API 4.0.2
    					// Collection<OWLClassExpression> currentClassSubClasses = EntitySearcher.getSuperClasses(((OWLClass)currentClass), o);
    					// OWL API 3.4.3
    					Collection<OWLClassExpression> currentClassSubClasses = ((OWLClass)currentClass).getSuperClasses(o);
    					nextLevelNodes.addAll(currentClassSubClasses);
    				}

    				// Lo registramos en la lista de abiertos
    				open_Nodes.add(currentClass);
    				
    			}
    			
    		}
    		
    		closeNodes.addAll(nextLevelNodes);
    	    		
    	}
    	
		return closeNodes;
    	
    }
    
    public static Double[] getAvgMax_AssertedSiblingsNoDeprecated ( OWLOntology ontology ) {
        
        Double accumuladoHermanos = 0.0;
        Double maxHermanos = 0.0;
        Double totalClassesNoDeprecated = 0.0;
        
        Set<OWLClass> owlClasses = ontology.getClassesInSignature();
        for ( OWLClass currentClass : owlClasses ) {
            if ( ! isADeprecatedClass(ontology, currentClass) ) {
                Double numHermanosCurrentClass = 0.0;
                // OWL API 4.0.2
                // Collection<OWLClassExpression> owlClassesPadres = EntitySearcher.getSuperClasses(currentClass, ontology);
                // OWL API 3.4.3
                Collection<OWLClassExpression> owlClassesPadres = currentClass.getSuperClasses(ontology);
                for ( OWLClassExpression currentFather : owlClassesPadres ) {
                    if ( OWLClassImpl.class.isInstance( currentFather ) ) {
                        // Calculamos los hijos que ser�n los hermanos del nodo actual...
                        // OWL API 4.0.2
                        // Collection<OWLClassExpression> owlClassesHijos = EntitySearcher.getSubClasses(((OWLClassImpl)currentFather), ontology);
                    	// OWL API 3.4.3
                    	Collection<OWLClassExpression> owlClassesHijos = ((OWLClassImpl)currentFather).getSubClasses(ontology);
                        for ( OWLClassExpression currentHijo : owlClassesHijos ) {
                            if ( OWLClassImpl.class.isInstance(currentHijo) ) {
                                numHermanosCurrentClass++;
                            }
                        }   
                    
                    }
                }
                // Quitamos uno al n�mero de hermanos ya que me incluye a mi mismo
                if ( numHermanosCurrentClass > 0 ) numHermanosCurrentClass--;
                accumuladoHermanos = accumuladoHermanos+numHermanosCurrentClass;
                if ( numHermanosCurrentClass > maxHermanos ) {
                    maxHermanos = numHermanosCurrentClass;
                }
                totalClassesNoDeprecated = totalClassesNoDeprecated+1;
            }
            
        }
        
        Double[] result = new Double[2];
        result[0] = (accumuladoHermanos/totalClassesNoDeprecated);
        result[1] = maxHermanos;
        return result;
                
    }
    
    public static Collection<OWLAnnotation> getLabelsOfAClass (OWLOntology ontology, OWLClass owlClass ) {
    	OWLAnnotationProperty label = ontology.getOWLOntologyManager().getOWLDataFactory().getOWLAnnotationProperty(OWLRDFVocabulary.RDFS_LABEL.getIRI());
    	// OWL API 4.0.2
        // return EntitySearcher.getAnnotations(owlClass, ontology, label);
    	// OWL API 3.4.3
    	return owlClass.getAnnotations(ontology, label);
    }
    
    public static Set<OWLClass> getAssertedClassesInitialLevel ( OWLOntology ontology ) {
        
        Set<OWLClass> results = new HashSet<OWLClass>();
        
        Set<OWLClass> allClasses = ontology.getClassesInSignature();
        for ( OWLClass currentClass : allClasses ) {
        	// OWL API 4.0.2
            //if ( ( EntitySearcher.getSuperClasses(currentClass, ontology).size() == 0 )
            //        && ( EntitySearcher.getEquivalentClasses(currentClass, ontology).size() == 0 ) ) {
        	// OWL API 3.4.3
        	if ( ( currentClass.getSuperClasses(ontology).size() == 0 )
        			&& ( currentClass.getEquivalentClasses(ontology).size() == 0 ) ) {
                results.add(currentClass);
            }
        }
        
        return results;
        
    }
    
    public static Set<OWLClass> filterOWLClassExpressionSetToOWLCLass (Set<OWLClassExpression> result ) {
    	
    	// Filtramos los resultados para tener �nicamente OWLClass...
        Set<OWLClass> result2 = new HashSet<OWLClass>();
        for ( OWLClassExpression currentOWLClassExpression : result ) {
            if ( currentOWLClassExpression instanceof OWLClass ) {
                result2.add((OWLClass)currentOWLClassExpression);
            }
        }
    	
        return result2;
        
    }
    
    public static Set<OWLClass> filter_RemoveEquivalentClassNoSiblings ( OWLOntology o, HashSet<OWLClass> siblings, HashSet<OWLClass> eqCandidates ) {
    	
    	HashSet<OWLClass> result = new HashSet<OWLClass>(siblings);
    	
    	// Para cada clase equivalente si una de las equivalentes est� en los hermanos, entonces la a�adimos...
    	Iterator<OWLClass> itEquivalenteClass = eqCandidates.iterator();
    	while ( itEquivalenteClass.hasNext() ) {
    		// OWL API 4.0.2
    		// Iterator<OWLClassExpression> itCurrentEqClasses = EntitySearcher.getEquivalentClasses(itEquivalenteClass.next(), o).iterator(); 
    		// OWL API 3.4.3
    		Iterator<OWLClassExpression> itCurrentEqClasses = itEquivalenteClass.next().getEquivalentClasses(o).iterator();
    		while ( itCurrentEqClasses.hasNext() ) {
    			OWLClassExpression currentEqClass = itCurrentEqClasses.next();
    			Iterator<OWLClass> itCurrentSibling = siblings.iterator();
    			while ( itCurrentSibling.hasNext() ) {
    				OWLClass currentSibling = itCurrentSibling.next();
    				if ( ( currentEqClass instanceof OWLClass ) && (currentSibling instanceof OWLClass) )  {
    					if ( ((OWLClass)currentEqClass).getIRI().toString().compareTo(currentSibling.getIRI().toString()) == 0 ) {
    						result.add( (OWLClass) currentEqClass );
    					}
    				}
        		}    			
    		}    		
    	}
    	
    	return result;
    }
    
    /*public static Set<OWLClass> getNextLevel ( OWLOntology ontology, Set<OWLClass> currentLevel ) {
        
        Set<OWLClassExpression> result = new HashSet<OWLClassExpression>();
        
        for ( OWLClass currentClass : currentLevel ) {
            result.addAll(currentClass.getSubClasses(ontology));
        }
        
        return filterOWLClassExpressionSetToOWLCLass(result);
    }*/
    
    /**
     * Remove a list of owl entities following the patterns visitor...
     * 
     * @param owlOntology
     * @param listEntity
     */
    public static void removeOWLEntity (OWLOntology owlOntology, List<OWLEntity> listEntity) {

    	OWLOntologyManager man = owlOntology.getOWLOntologyManager();
    	
    	// We create the remover...
    	// OWL API 4.0.2
    	// OWLEntityRemover remover = new OWLEntityRemover(Collections.singleton(owlOntology));
    	// OWL API 3.4.3
    	OWLEntityRemover remover = new OWLEntityRemover(man, Collections.singleton(owlOntology));
    	
    	
    	for ( OWLEntity currentEntity : listEntity ) {
    		currentEntity.accept(remover);
    	}
    	
    	man.applyChanges(remover.getChanges());
    	
    }
    
    public static void removeOWLAnnotation ( OWLOntology owlOntology, OWLClass owlClass, OWLAnnotation currentAnnotation) {
    	
    	OWLOntologyManager man = owlOntology.getOWLOntologyManager();
    	
    	// We create the remover...
    	RemoveAxiom rmAxiom = new RemoveAxiom(owlOntology, owlOntology.getOWLOntologyManager().getOWLDataFactory().getOWLAnnotationAssertionAxiom(owlClass.getIRI(), currentAnnotation));
    	RemoveOntologyAnnotation remover = new RemoveOntologyAnnotation(owlOntology, currentAnnotation);
    	man.applyChange(rmAxiom);
    	
    }

    public static void removeOWLAnnotation ( OWLOntology owlOntology, OWLClass owlClass, List<OWLAnnotation> listAnnotations) {
    	
    	// We create the remover...
    	for ( OWLAnnotation currentAnnotation : listAnnotations ) {
    		removeOWLAnnotation(owlOntology, owlClass, currentAnnotation);
    	}
    	
    }
    

	 public static File saveOntology (File outputFile, OWLOntology o ) throws OWLOntologyStorageException {

		 o.getOWLOntologyManager().saveOntology(o, IRI.create(outputFile.toURI()));
		 
		 return outputFile;
		 
	 }
    
}
