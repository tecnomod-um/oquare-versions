package um.oquare.versions;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Comparator;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.BubastisPreprocessedFile;
import um.gwt.shared.oquare.model.Oquare;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;


public class DownloadedInfoFile2BubastisPreprocessedFiles {
	
	public static Boolean createFiles(File corpusDownloadInformation, File outputFolder) throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		
		// STEP 1: check that the file exists and it is a file
		if (!((corpusDownloadInformation.exists()) && (corpusDownloadInformation.isFile()))) {
			throw new IllegalStateException("The file ("+ corpusDownloadInformation.getAbsolutePath()+ ") does not exist or is not a file.");
		}
		
		// STEP 2: load the file and create the Excel 
		CorpusDownloadInformation cdi = (CorpusDownloadInformation) LoadFromXML.file2obj(CorpusDownloadInformation.class, corpusDownloadInformation);
		
		// STEP 3: ordenar
		// Creamos el comparador
		Comparator<OntologyVersionDownloadInformation> comparador = new Comparator<OntologyVersionDownloadInformation>() {
			@Override
			public int compare(OntologyVersionDownloadInformation o1, OntologyVersionDownloadInformation o2) {
				return o1.getOntologyVersion().getDate().compareTo(o2.getOntologyVersion().getDate());
			}
		};
		// Ordenamos
		Collections.sort(cdi.getSuccessesful(), comparador);
		Collections.sort(cdi.getError(), comparador);
		
		// Añadimos un fichero de preprocesado por cada dos versiones consecutivas
		for ( int i = 0; i < cdi.getSuccessesful().size()-1; i++ ) {
			// Ontology 1
			Oquare ontology1OquareResults = (Oquare) LoadFromXML.file2obj(Oquare.class, new File(cdi.getSuccessesful().get(i).getLocalPath()));
			File ontology1File = new File(ontology1OquareResults.getOquareGeneralInformation().getOntologyInformation().getLocalPath());
			// Ontology 2
			Oquare ontology2OquareResults = (Oquare) LoadFromXML.file2obj(Oquare.class, new File(cdi.getSuccessesful().get(i+1).getLocalPath()));
			File ontology2File = new File(ontology2OquareResults.getOquareGeneralInformation().getOntologyInformation().getLocalPath());
			// Create the preprocessed file
			BubastisPreprocessedFile prep = new BubastisPreprocessedFile(
					ontology1OquareResults.getOquareGeneralInformation().getOntologyInformation(), 
					ontology1File, 
					ontology2OquareResults.getOquareGeneralInformation().getOntologyInformation(), 
					ontology2File);
			
			// Save in the output dir
			File outputFile = new File(outputFolder.getPath()+File.separator+"diff"+i+"_proprocessed.xml");
			SaveAsXML.obj2file(prep, outputFile);
		}
		
		return true;
		
	}
	
}
