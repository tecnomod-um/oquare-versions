package um.cmd;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.logging.Logger;

import javax.xml.bind.JAXBException;

import um.library.cmdio.CmdInputOutput;
import um.library.poi.Book;
import um.library.regex.MyRegexParsers;

public class DownloadedInfoFile2Excel {

	public static String HTML_ROW_FILE_NAME = "summaryRow.html";
	public static String EXCEL_FILE_NAME = "oquareMetrics.xlsx";
	
	public static void main(String[] args) throws Exception {
		
		try {
			Logger.getAnonymousLogger().info(
					"Executing the routine for downloading a corpus file: "+ CmdInputOutput.toString(args));
			long time_start = System.currentTimeMillis();
			run(args);
			long time_end = System.currentTimeMillis();
			Logger.getAnonymousLogger().info(
					"Finish. Execution Time = " + (time_end - time_start)+ " msec");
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
			throw new IllegalArgumentException("The --corpusFile file must exist");
		}
		
		// Check the replace paramters...
		String replaceFilePathStr = MyRegexParsers.extractInputParameter("replaceFilePath", inputParameters);
		Boolean replaceFilePath = null;
		String orgString = null;
		String rpcString = null;
		if  ( ( replaceFilePathStr != null ) ) {
			if ( replaceFilePathStr.trim().compareToIgnoreCase("true") == 0 ) {
				//replaceFilePath = true;
				orgString = MyRegexParsers.extractInputParameter("orgString", inputParameters);
				rpcString = MyRegexParsers.extractInputParameter("rpcString", inputParameters);
				
				if ( orgString == null ) {
					throw new IllegalArgumentException("The parameter --orgString is dependant of --replaceFilePath and musts exists.");					
				}
				
				if ( rpcString == null ) {
					throw new IllegalArgumentException("The parameter --rpcString is dependant of --replaceFilePath and musts exists.");					
				}
				replaceFilePath = true;
			}
			else if ( replaceFilePathStr.trim().compareToIgnoreCase("false") == 0 ) {
				replaceFilePath = false;
			}
			else {
				throw new IllegalArgumentException("The parameter --replaceFilePath file must be true or false.");
			}
		}
		
		// Create the book
		Book book = null;
		if ( replaceFilePath ) {
			book = um.oquare.versions.DownloadedInfoFile2ExcelFile.createBook(new File(downloadedInfoFile), orgString, rpcString);
		}
		else {
			book = um.oquare.versions.DownloadedInfoFile2ExcelFile.createBook(new File(downloadedInfoFile));
		}
		
		// Save the book in the same folder than the download info file
		File downloadedInfoFileFile = new File(downloadedInfoFile);
		File outputFile = new File(downloadedInfoFileFile.getParentFile().getAbsolutePath()+File.separator+EXCEL_FILE_NAME);
		book.saveAsExcelFile(outputFile);
		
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
				+ "\t2. --downloadedInfoFile XX: with a XML corpus to be filtered"
				+ "\n";
		strDescParam = strDescParam
				+ "\t4. --replaceFilePath YY: true or false. If true, replace in the file path the occurrences of --orgString by --rpcString"
				+ "\n";
		strDescParam = strDescParam
				+ "\t5. --orgString YY: depends on the replaceFilePath paramter "
				+ "\n";
		strDescParam = strDescParam
				+ "\t6. --rpcString YY: depends on the replaceFilePath paramter "
				+ "\n";

		return strDescParam;

	}
	
	

}
