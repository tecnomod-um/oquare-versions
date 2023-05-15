package um.oquare.versions;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareModel;
import um.library.poi.Array;
import um.library.poi.Array.ArrayType;
import um.library.poi.Book;
import um.library.poi.Matrix;
import um.library.xml.LoadFromXML;


public class DownloadedInfoFile2ExcelFile_OquareModels {

	static Matrix[] generateOquareModel_Matrixes (Book book, CorpusDownloadInformation cdi, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		Matrix[] results = new Matrix[2];
		results[0] = generateOquareModel_Characteristic_Matrix(book, cdi, mapDisplayLabels);
		results[1] = generateOquareModel_Subcharacteristic_Matrix(book, cdi, mapDisplayLabels); 
		return results;
	}

	
	// 
	// METHOD TO GENERATE CHARACTERISTICS MATRIX
	//
	
	private static Matrix generateOquareModel_Characteristic_Matrix (Book book, CorpusDownloadInformation cdi, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// Create the matrix
		Matrix matrix = new Matrix(book, "OquareCharacteristics");
		// Create the titled
		Array titles = generateOquareModels_Characteristic_Matrix_TitledRow();
		matrix.add(titles);
		// Create the rows with oquare results
		for ( OntologyVersionDownloadInformation v : cdi.getSuccessesful() ) {
			Oquare metricsValues = (Oquare) LoadFromXML.file2obj(Oquare.class, new File(v.getLocalPath()));
			Array row = generateOquarModels_Characteristic_Matrix_Rows(v, titles, metricsValues.getOquareModel(), mapDisplayLabels);
			matrix.add(row);
		}
		return matrix;		
	}
	
	private static Array generateOquareModels_Characteristic_Matrix_TitledRow() {
		Array rowTitles = new Array(ArrayType.ROW);
		rowTitles.add("Ontology name");
		rowTitles.add("Id global");
		rowTitles.add("Id version");
		rowTitles.add("Display label");
		rowTitles.add("Year");
		rowTitles.add("Month");
		rowTitles.add("Day");
		rowTitles.add("Hour");
		// OquareModelFunctionalAdequacy				
		rowTitles.add("FunctionalAdequacy");	
		// OquareModelMaintainability
		rowTitles.add("Maintainability");	
		// OquareModelReliability
		rowTitles.add("Reliability");
		// OquareModelOperability
		rowTitles.add("Operability");
		// OquareModelStructural
		rowTitles.add("Structural");	
		// OquareModelTransferability
		rowTitles.add("Transferability");
		// OquareModelCompatibility
		rowTitles.add("Compatibility");
		return rowTitles;
	}
	
	private static Array generateOquarModels_Characteristic_Matrix_Rows(OntologyVersionDownloadInformation ovdi, Array titles, OquareModel modelValues, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
		Array row = new Array(ArrayType.ROW);
		row.add(ovdi.getOntologyVersion().getName());
		row.add(ovdi.getOntologyVersion().getIdGlobal());
		row.add("v."+ovdi.getOntologyVersion().getIdVersion());
		if ( mapDisplayLabels.get(ovdi) != null ) {
			row.add(mapDisplayLabels.get(ovdi));
		}
		else {
			row.add("---");
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(ovdi.getOntologyVersion().getDate());
		row.add(cal.get(Calendar.YEAR));
		row.add(cal.get(Calendar.MONTH)+1);
		row.add(cal.get(Calendar.DAY_OF_MONTH));
		SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
		row.add(df.format(cal.getTime()));
		// OquareModelFunctionalAdequacy
		row.add(modelValues.getOquareModelFunctionalAdequacy().getFunctionalAdequacy());
		// OquareModelMaintainability
		row.add(modelValues.getOquareModelMaintainability().getMaintainability());	
		// OquareModelReliability
		row.add(modelValues.getOquareModelReliability().getReliability());
		// OquareModelOperability
		row.add(modelValues.getOquareModelOperability().getOperability());
		// OquareModelStructural
		row.add(modelValues.getOquareModelStructural().getStructural());
		// OquareModelTransferability
		row.add(modelValues.getOquareModelTransferability().getTransferability());
		// OquareModelCompatibility
		row.add(modelValues.getOquareModelCompatibility().getCompatibility());
		return row;
	}
	
	
	// 
	// METHOD TO GENERATE SUBCHARACTERISTICS MATRIX
	// 
	
	private static Matrix generateOquareModel_Subcharacteristic_Matrix (Book book, CorpusDownloadInformation cdi, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// Create the matrix
		Matrix matrix = new Matrix(book, "OquareSubcharacteristics");
		// Create the titled
		Array titles = generateOquareModels_Subcharacteristic_Matrix_TitledRow();
		matrix.add(titles);
		// Create the rows with oquare results
		for ( OntologyVersionDownloadInformation v : cdi.getSuccessesful() ) {
			Oquare metricsValues = (Oquare) LoadFromXML.file2obj(Oquare.class, new File(v.getLocalPath()));
			Array row = generateOquarModels_Subcharacteristic_Matrix_Rows(v, titles, metricsValues.getOquareModel(), mapDisplayLabels);
			matrix.add(row);
		}
		return matrix;		
	}
	
	private static Array generateOquareModels_Subcharacteristic_Matrix_TitledRow() {
		Array rowTitles = new Array(ArrayType.ROW);
		rowTitles.add("Ontology name");
		rowTitles.add("Id global");
		rowTitles.add("Id version");
		rowTitles.add("Display label");
		rowTitles.add("Year");
		rowTitles.add("Month");
		rowTitles.add("Day");
		rowTitles.add("Hour");
		// OquareModelFunctionalAdequacy				
		rowTitles.add("Reference Ontology");	
		rowTitles.add("Controlled Vocabulary");
		rowTitles.add("Schema And Value Reconciliation");	
		rowTitles.add("Consistent Search And Query");	
		rowTitles.add("Knowledge Acquisition");	
		rowTitles.add("Clustering And Similarity");	
		rowTitles.add("Indexing And Linking");	
		rowTitles.add("Results Representation");	
		rowTitles.add("Text Analysis");	
		rowTitles.add("Guidance And Decision Trees");	
		rowTitles.add("Knowledge Reuse	Infering");
		// OquareModelMaintainability
		rowTitles.add("Modularity");	
		rowTitles.add("Reusability");	
		rowTitles.add("Analysability");	
		rowTitles.add("Changeability");	
		rowTitles.add("Modification Stability");	
		rowTitles.add("Testeability");
		// OquareModelReliability
		rowTitles.add("Recoverability");	
		rowTitles.add("Availability");
		// OquareModelOperability
		rowTitles.add("Lerneability");
		// OquareModelStructural
		rowTitles.add("Formalisation");	
		rowTitles.add("Formal Relation Support");	
		rowTitles.add("Cohesion");	
		rowTitles.add("Consistency");
		rowTitles.add("Redundancy");
		rowTitles.add("Tagledness");
		// OquareModelTransferability
		rowTitles.add("Adaptability");
		// OquareModelCompatibility
		rowTitles.add("Replaceability");
		return rowTitles;
	}
	
	private static Array generateOquarModels_Subcharacteristic_Matrix_Rows(OntologyVersionDownloadInformation ovdi, Array titles, OquareModel modelValues, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
		Array row = new Array(ArrayType.ROW);
		row.add(ovdi.getOntologyVersion().getName());
		row.add(ovdi.getOntologyVersion().getIdGlobal());
		row.add("v."+ovdi.getOntologyVersion().getIdVersion());
		if ( mapDisplayLabels.get(ovdi) != null ) {
			row.add(mapDisplayLabels.get(ovdi));
		}
		else {
			row.add("---");
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(ovdi.getOntologyVersion().getDate());
		row.add(cal.get(Calendar.YEAR));
		row.add(cal.get(Calendar.MONTH)+1);
		row.add(cal.get(Calendar.DAY_OF_MONTH));
		SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
		row.add(df.format(cal.getTime()));
		// OquareModelFunctionalAdequacy
		row.add(modelValues.getOquareModelFunctionalAdequacy().getReferenceOntology()); // "Reference Ontology"	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getControlledVocabulary()); // "Controlled Vocabulary"
		row.add(modelValues.getOquareModelFunctionalAdequacy().getSchemaAndValueReconciliation()); // "Schema And Value Reconciliation" 	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getConsistentSearchAndQuery()); // "Consistent Search And Query"	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getKnowledgeAcquisition()); // "Knowledge Acquisition"	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getClusteringAndSimilarity()); // "Clustering And Similarity"	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getIndexingAndLinking()); // "Indexing And Linking"	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getResultsRepresentation()); // "Results Representation"	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getTextAnalysis()); // "Text Analysis"	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getGuidanceAndDecisionTrees()); // "Guidance And Decision Trees"	
		row.add(modelValues.getOquareModelFunctionalAdequacy().getKnowledgeReuse()); // "Knowledge Reuse	Infering"
		// OquareModelMaintainability
		row.add(modelValues.getOquareModelMaintainability().getModularity()); // "Modularity"	
		row.add(modelValues.getOquareModelMaintainability().getReusability()); // "Reusability"	
		row.add(modelValues.getOquareModelMaintainability().getAnalysability()); // "Analysability"	
		row.add(modelValues.getOquareModelMaintainability().getChangeability()); // "Changeability"	
		row.add(modelValues.getOquareModelMaintainability().getModificationStability()); // "Modification Stability"	
		row.add(modelValues.getOquareModelMaintainability().getTesteability()); // "Testeability"
		// OquareModelReliability
		row.add(modelValues.getOquareModelReliability().getRecoverability()); // "Recoverability"	
		row.add(modelValues.getOquareModelReliability().getAvailability()); //"Availability"
		// OquareModelOperability
		row.add(modelValues.getOquareModelOperability().getLerneability()); // "Lerneability"
		// OquareModelStructural
		row.add(modelValues.getOquareModelStructural().getFormalisation()); // "Formalisation"	
		row.add(modelValues.getOquareModelStructural().getFormalRelationSupport()); // "Formal Relation Support"	
		row.add(modelValues.getOquareModelStructural().getCohesion()); // "Cohesion"	
		row.add(modelValues.getOquareModelStructural().getConsistency()); // "Consistency	
		row.add(modelValues.getOquareModelStructural().getRedundancy()); // "Redundancy"	
		row.add(modelValues.getOquareModelStructural().getTagledness()); // "Tagledness"
		// OquareModelTransferability
		row.add(modelValues.getOquareModelTransferability().getAdaptability()); // "Adaptability"
		// OquareModelCompatibility
		row.add(modelValues.getOquareModelCompatibility().getReplaceability()); // "Replaceability"
		return row;
	}
	
}
