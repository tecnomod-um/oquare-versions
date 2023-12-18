package um.oquare.versions;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.bind.JAXBException;
import um.gwt.shared.oquare.model.BubastisDiffSummary;
import um.gwt.shared.oquare.model.BubastisPreprocessedFile;
import um.gwt.shared.oquare.model.BubastisReport2Ontologies;
import um.gwt.shared.oquare.model.OquareGeneralInformation;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.oquare.versions.tools.BubastisRestWrapper;

public class BubastisPreprocessedFile2BubastisDiffSummary {
	
	public static final String PROCESED_SUFFIX = "done";
	
	public static File calculateDiffs(File bubastisPreprocessedFile) throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		
		// STEP 1: check that the file exists and it is a file
		if (!((bubastisPreprocessedFile.exists()) && (bubastisPreprocessedFile.isFile()))) {
			throw new IllegalStateException("The file ("+ bubastisPreprocessedFile.getAbsolutePath()+ ") does not exist or is not a file.");
		}
		
		// STEP 2: load the file and create the Excel 
		BubastisPreprocessedFile bpf = (BubastisPreprocessedFile) LoadFromXML.file2obj(BubastisPreprocessedFile.class, bubastisPreprocessedFile);
		
		// STEP 3: aplicamos bubastic
		// Ontology 1
		File ontology1File = bpf.getOntologyFile1();
		// Ontology 2
		File ontology2File = bpf.getOntologyFile2();
		// Obtain the diff
		BubastisDiffSummary diff = BubastisRestWrapper.applyBubastis(ontology1File, ontology2File);
			
		// Create the report of 2 versions
		BubastisReport2Ontologies report2ont = new BubastisReport2Ontologies();
		OquareGeneralInformation ogi1 = new OquareGeneralInformation();
		ogi1.setOntologyInformation(bpf.getOntologyInformation1());		
		report2ont.setOntology1(ogi1);
		OquareGeneralInformation ogi2 = new OquareGeneralInformation();
		ogi2.setOntologyInformation(bpf.getOntologyInformation2());
		report2ont.setOntology2(ogi2);
		report2ont.setBubastisDiffSummary(diff);
			
		// Save the report and delete the old info file
		File outputFile = new File(bubastisPreprocessedFile.getParent()+File.separator+bubastisPreprocessedFile.getName()+PROCESED_SUFFIX);
		SaveAsXML.obj2file(report2ont, outputFile);
		bubastisPreprocessedFile.delete();
		
		return outputFile;
		
	}
	
}
