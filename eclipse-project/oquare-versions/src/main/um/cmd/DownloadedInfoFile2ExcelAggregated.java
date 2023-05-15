package um.cmd;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

import javax.xml.bind.JAXBException;

import um.library.cmdio.CmdInputOutput;
import um.library.poi.Book;
import um.library.regex.MyRegexParsers;
import um.oquare.versions.DownloadedInfoFile2ExcelFile;

public class DownloadedInfoFile2ExcelAggregated {

	private static String DOWNLOADED_INFO_FILE_SEPARATOR = ",";
	
	public static void main(String[] args) throws Exception {
		
		try {
			Logger.getAnonymousLogger().info("Executing the routine for downloading a corpus file: " + CmdInputOutput.toString(args));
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
		String downloadedInfoFilesStr = MyRegexParsers.extractInputParameter("downloadedInfoFiles", inputParameters);
		
		String outputFileStr = MyRegexParsers.extractInputParameter("outputFile", inputParameters);
		
		// NOT NULL inputs... if any of them was null, throw exception...
		if ( downloadedInfoFilesStr == null) {
			throw new IllegalArgumentException("The --downloadedInfoFiles parameter can not be null");
		}
		
		// NOT NULL inputs... if any of them was null, throw exception...
		if ( outputFileStr == null) {
			throw new IllegalArgumentException("The --outputFile parameter can not be null");
		}
		
		// Check exist input files
		String[] downloadedInfoFiles = downloadedInfoFilesStr.split(DOWNLOADED_INFO_FILE_SEPARATOR);
		for ( String downloadedInfoFile : downloadedInfoFiles ) {
			if ( ! ( new File(downloadedInfoFile) ).exists() ) {
				throw new IllegalArgumentException("The --downloadedInfoFiles file must exist");
			}
		}
		
		// Check exist output file exists
		File outputFile = new File(outputFileStr);
		if ( outputFile.exists() ) {
			throw new IllegalArgumentException("The --outputFile file must not exist");
		}
		
		// Create the book
		List<File> rowList = new LinkedList<File>();
		List<Book> bookList = new LinkedList<Book>();
		for ( String downloadedInfoFile : downloadedInfoFiles ) {
			File currentDownloadedInfoFile = new File(downloadedInfoFile);
			Book currentBbook = um.oquare.versions.DownloadedInfoFile2ExcelFile.createBook(currentDownloadedInfoFile);
			bookList.add(currentBbook);
			
			// Load the HTML row if exists...x
			File htmlRow = new File(currentDownloadedInfoFile.getParent()+File.separator+DownloadedInfoFile2Excel.HTML_ROW_FILE_NAME);
			if ( ( htmlRow.exists()) && ( htmlRow.isFile() ) ) {
				rowList.add(htmlRow);
			}
			
		}
		
		// Save the book in the same folder than the download info file
		Book[] bookArray = new Book[bookList.size()];
		int index = 0;
		for ( Book currentBook : bookList ) {
			bookArray[index] = currentBook;
			index++;
		}
		Book aggregatedBook = DownloadedInfoFile2ExcelFile.createGlobalBook(bookArray);
		aggregatedBook.saveAsExcelFile(outputFile);
		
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
				+ "\t1. --downloadedInfoFiles XX: list of paths (separated by ,) with the downloadedInfoFiles"
				+ "\n";
		strDescParam = strDescParam
				+ "\t2. --outputFile XX: file where the excel will be saved"
				+ "\n";

		return strDescParam;

	}

}
