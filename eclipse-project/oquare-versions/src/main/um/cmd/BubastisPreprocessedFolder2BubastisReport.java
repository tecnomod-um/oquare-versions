package um.cmd;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.logging.Logger;

import javax.xml.bind.JAXBException;

import org.apache.commons.io.FileUtils;

import um.gwt.shared.oquare.model.BubastisReport;
import um.gwt.shared.oquare.model.BubastisReport2Ontologies;
import um.library.cmdio.CmdInputOutput;
import um.library.regex.MyRegexParsers;
import um.library.xml.LoadFromXML;
import um.library.xml.SaveAsXML;
import um.oquare.versions.BubastisPreprocessedFile2BubastisDiffSummary;

public class BubastisPreprocessedFolder2BubastisReport {

	public static String BUBASTIS_REPORT_FILE = "bubastisReport.xml";
	
	public static void main(String[] args) throws Exception {
		
		try {
			Logger.getAnonymousLogger().info("Executing the routine for downloading a corpus file: "+ CmdInputOutput.toString(args));
			long time_start = System.currentTimeMillis();
			run(args);
			long time_end = System.currentTimeMillis();
			Logger.getAnonymousLogger().info("Finish. Execution Time = " + (time_end - time_start)+ " msec");
		} catch (Exception ex) {
			Logger.getAnonymousLogger().severe("ERROR found: \n" + Arrays.toString(ex.getStackTrace()));
			ex.printStackTrace();
			throw ex;
		}

	}

	public static File run(String[] args) throws SecurityException, IllegalArgumentException, IOException, JAXBException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		// Compose all the parameters as a single line...
		String inputParameters = CmdInputOutput.toString(args);
		
		// Show the help...
		if ( ( args.length == 0 ) || ( inputParameters.contains("--help") ) ) {
			System.out.println(getDescriptionOfParameters());
			System.exit(0);
		}
		
		// Extract the parameters according to the format...
		String bubastisPreprocessedFolderStr = MyRegexParsers.extractInputParameter("bubastisPreprocessedFolder", inputParameters);
		
		// NOT NULL inputs... if any of them was null, throw exception...
		if ( bubastisPreprocessedFolderStr == null) {
			throw new IllegalArgumentException("The --bubastisPreprocessedFolder parameter can not be null");
		}
		
		// Check exist input files
		File bubastisPreprocessedFolder = new File(bubastisPreprocessedFolderStr);
		if ( ( ! ( bubastisPreprocessedFolder ).exists() ) || ( ! bubastisPreprocessedFolder.isDirectory() ) ) {
			throw new IllegalArgumentException("The --bubastisPreprocessedFolder file must exist and be a directory");
		}
			
		// Create the report
		String[] bubastisReport2Ontologies = bubastisPreprocessedFolder.list(new FilenameFilter() {
			@Override
			public boolean accept(File dir, String name) {
				File myFile = new File(dir.getAbsolutePath()+File.separator+name);
				if ( ( myFile.isFile() ) && ( myFile.getAbsolutePath().endsWith(BubastisPreprocessedFile2BubastisDiffSummary.PROCESED_SUFFIX) ) ) {
					return true;
				}
				return false;
			}
		});
		
		BubastisReport bubReport = new BubastisReport();
		for ( String currentBubastisReport2OntologiesStr : bubastisReport2Ontologies ) {
			File currentBubastisReport2Ontologies = new File(bubastisPreprocessedFolder.getPath()+File.separator+currentBubastisReport2OntologiesStr);
			BubastisReport2Ontologies report = (BubastisReport2Ontologies) LoadFromXML.file2obj(BubastisReport2Ontologies.class, currentBubastisReport2Ontologies);
			bubReport.getReports().add(report);
		}
		
		// Borramos las carpeta del procesado
		FileUtils.deleteDirectory(bubastisPreprocessedFolder);
		
		// Save the bubastis report in the same folder than the download info file
		File outputFile = new File(bubastisPreprocessedFolder.getParentFile().getAbsolutePath()+File.separator+BUBASTIS_REPORT_FILE);
		SaveAsXML.obj2file(bubReport, outputFile);
		
		return outputFile;
		
	}

	/**
	 * Describe the format of the parameters for this method
	 * 
	 * @return String describing the format of the parameters
	 */
	private static String getDescriptionOfParameters() {

		String strDescParam = "\n\n";
		strDescParam = strDescParam + "Check the parameters of the method."
				+ "\n";
		strDescParam = strDescParam
				+ "\t2. --bubastisPreprocessedFolder XX: ..."
				+ "\n";

		return strDescParam;

	}
	
	

}
