package um.oquare.versions;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.JAXBException;

import um.cmd.BubastisPreprocessedFolder2BubastisReport;
import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.BubastisReport;
import um.library.poi.Array;
import um.library.poi.Array.ArrayType;
import um.library.poi.Book;
import um.library.poi.Matrix;
import um.library.xml.LoadFromXML;

public class DownloadedInfoFile2ExcelFile {
	
	protected static Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels;
	
	public static Book createBook(File corpusDownloadInformation) throws SecurityException, IllegalArgumentException, IOException, JAXBException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		return createBook(corpusDownloadInformation, "", "");
	}
	
	public static Book createBook(File corpusDownloadInformation, String rpcOld, String rpcNew) throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		// STEP 1: check that the file exists and it is a file
		if (!((corpusDownloadInformation.exists()) && (corpusDownloadInformation.isFile()))) {
			throw new IllegalStateException("The file ("+ corpusDownloadInformation.getAbsolutePath()+ ") does not exist or is not a file.");
		}

		// STEP 2: create the excel
		Book book = new Book();
		
		// STEP 3: load the file and create the Excel 
		CorpusDownloadInformation cdi = (CorpusDownloadInformation) LoadFromXML.file2obj(CorpusDownloadInformation.class, corpusDownloadInformation);
		
		// STEP 3.1: ordenar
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
		
		// Asignamos el display label
		mapDisplayLabels = new HashMap<OntologyVersionDownloadInformation, Integer>();
		Integer idOntologyVersion = 1;
		for ( OntologyVersionDownloadInformation currentVariable : cdi.getSuccessesful() ) {
			mapDisplayLabels.put(currentVariable, idOntologyVersion);
			idOntologyVersion++;
		}
		
		// STEP 3.1: worksheet 1, corpus information matrix
		generateCorpusInformationMatrix(book, corpusDownloadInformation, rpcOld, rpcNew);
		
		// STEP 3.2: worksheet 2, mistakes vs well processed
		generateErrorMatrix(book, cdi);
		
		// STEP 3.3: worksheet 3, performance information
		DownloadedInfoFile2ExcelFile_PerformanceInformation.generatePerformanceInformation_Matrix(book, cdi, mapDisplayLabels);
		
		// STEP 3.4: worksheet 4, basic metrics
		DownloadedInfoFile2ExcelFile_OquareBasicMetrics.generateBasicMetric_Matrix(book, cdi, mapDisplayLabels);
		
		// STEP 3.5: worksheet 5, oquare metrics
		DownloadedInfoFile2ExcelFile_OquareMetrics.generateOquareMetric_Matrix(book, cdi, mapDisplayLabels);
		
		// STEP 3.6: worksheet 6, oquare metrics scaled
		DownloadedInfoFile2ExcelFile_OquareMetricsScaled.generateOquareMetric_Matrix(book, cdi, mapDisplayLabels);
		
		// STEP 3.7: worksheet 7, scale apply to calculate the models
		DownloadedInfoFile2ExcelFile_OquareScaleConfiguration.generateOquareScaleConfiguartion_Matrix(book, cdi, mapDisplayLabels);
		
		// STEP 3.8: worksheet 8, oquare model
		DownloadedInfoFile2ExcelFile_OquareModels.generateOquareModel_Matrixes(book, cdi, mapDisplayLabels);
		
		// STEP 3.9: worksheet 9, bubastis results
		File bubastisReportFile = new File(corpusDownloadInformation.getParent()+File.separator+BubastisPreprocessedFolder2BubastisReport.BUBASTIS_REPORT_FILE);
		if ( bubastisReportFile.exists() ) {
			BubastisReport bubReport = (BubastisReport) LoadFromXML.file2obj(BubastisReport.class, bubastisReportFile);
			DownloadedInfoFile2ExcelFile_BubastisReport.generateBubastisReport_Matrix(book, bubReport, mapDisplayLabels);
		}
		
		return book;
	}
	
	public static Book createGlobalBook(Book... books) throws IOException, JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {

		// STEP 1: create the excel
		Book book = new Book();

		// STEP 2: merge the matrixes
		mergeMatrix(0, book, books);
		mergeMatrix(1, book, books);
		mergeMatrix(2, book, books);
		mergeMatrix(3, book, books);
		mergeMatrix(4, book, books);
		mergeMatrix(5, book, books);
 
		// STEP 3: return the merged book
		return book;
		
	}
	
	private static Matrix mergeMatrix (int index, Book dstBook, Book... books) {
		Matrix m = null;
		for ( Book currentBook : books ) {
			Matrix currentMatrix = currentBook.getMatrixList().get(index);
			if ( m == null ) {
				m = new Matrix(dstBook, currentMatrix.getWorksheetName());
				m.add(currentMatrix.get(0));
			}	
			for ( int i=1; i<currentMatrix.size(); i++) {
				m.add(currentMatrix.get(i));
			}
		}
		return m;
	}
	
	private static Matrix generateCorpusInformationMatrix (Book book, File intputFile, String rpcOld, String rpcNew) {
		// Create the matrix
		Matrix matrix = new Matrix(book, "Corpus information");
		// Create the titled
		Array rowTitle = new Array(ArrayType.ROW);
		rowTitle.add("Corpus information link:");
		matrix.add(rowTitle);
		// Create the rows
		Array row = new Array(ArrayType.ROW);
		row.add(intputFile.getAbsolutePath().replace(rpcOld, rpcNew));
		matrix.add(row);
		return matrix;
	}
	
	private static Matrix generateErrorMatrix (Book book, CorpusDownloadInformation cdi) {
		// Create the matrix
		Matrix matrix = new Matrix(book, "Process state");
		// Create the titled
		Array rowTitles = new Array(ArrayType.ROW);
		rowTitles.add("Ontology name");
		rowTitles.add("Id global");
		rowTitles.add("Id version");
		rowTitles.add("Display label");
		rowTitles.add("Year");
		rowTitles.add("Month");
		rowTitles.add("Day");
		rowTitles.add("Hour");
		rowTitles.add("Was processed?");
		rowTitles.add("Error message");
		matrix.add(rowTitles);
		// Create the rows with processed ontologies
		for ( OntologyVersionDownloadInformation v : cdi.getSuccessesful() ) {
			Array processedRow = new Array(ArrayType.ROW);
			processedRow.add(v.getOntologyVersion().getName());
			processedRow.add(v.getOntologyVersion().getIdGlobal());
			processedRow.add("v."+v.getOntologyVersion().getIdVersion());
			if ( mapDisplayLabels.get(v) != null ) {
				processedRow.add(mapDisplayLabels.get(v));
			}
			else {
				processedRow.add("---");
			}
			Calendar cal = Calendar.getInstance();
			cal.setTime(v.getOntologyVersion().getDate());
			processedRow.add(cal.get(Calendar.YEAR));
			processedRow.add(cal.get(Calendar.MONTH)+1);
			processedRow.add(cal.get(Calendar.DAY_OF_MONTH));
			SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
			processedRow.add(df.format(cal.getTime()));
			processedRow.add(true);
			processedRow.add("");
			matrix.add(processedRow);
		}
		// Create the rows with error ontologies
		for ( OntologyVersionDownloadInformation v : cdi.getError() ) {
			Array errorRow = new Array(ArrayType.ROW);
			errorRow.add(v.getOntologyVersion().getName());
			errorRow.add(v.getOntologyVersion().getIdGlobal());
			errorRow.add("v."+v.getOntologyVersion().getIdVersion());
			Calendar cal = Calendar.getInstance();
			cal.setTime(v.getOntologyVersion().getDate());
			errorRow.add(cal.get(Calendar.YEAR));
			errorRow.add(cal.get(Calendar.MONTH)+1);
			errorRow.add(cal.get(Calendar.DAY_OF_MONTH));
			SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
			errorRow.add(df.format(cal.getTime()));
			errorRow.add(false);
			errorRow.add(v.getLocalPath());
			matrix.add(errorRow);
		}
		return matrix;
	}
	
}
