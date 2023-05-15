package um.cmd;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.logging.Logger;

import javax.xml.bind.JAXBException;

import um.library.cmdio.CmdInputOutput;
import um.library.regex.MyRegexParsers;

public class DownloadedInfoFile2BubastisPreprocessedFiles {

	public static String BUBASTIS_REPORT_FOLDER = "tmpBubastisPreprocessedFolder";
	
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
		String downloadedInfoFile = MyRegexParsers.extractInputParameter("downloadedInfoFile", inputParameters);
		
		// NOT NULL inputs... if any of them was null, throw exception...
		if ( downloadedInfoFile == null) {
			throw new IllegalArgumentException("The --downloadedInfoFile parameter can not be null");
		}
		
		// Check exist input files
		if ( ! ( new File(downloadedInfoFile) ).exists() ) {
			throw new IllegalArgumentException("The --downloadedInfoFile file must exist");
		}
		
		// Save the pre-processed bubastis report files
		File downloadedInfoFileFile = new File(downloadedInfoFile);
		File outputFolder = new File(downloadedInfoFileFile.getParentFile().getAbsolutePath()+File.separator+BUBASTIS_REPORT_FOLDER);
		outputFolder.mkdir();
		um.oquare.versions.DownloadedInfoFile2BubastisPreprocessedFiles.createFiles(downloadedInfoFileFile, outputFolder);
		
		return outputFolder;
		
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
				+ "\t2. --downloadedInfoFile XX: with a XML corpus to be filtered"
				+ "\n";

		return strDescParam;

	}
	
	

}
