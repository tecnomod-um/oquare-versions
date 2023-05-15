package um.oquare.versions;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareBasicMetrics;
import um.library.poi.Array;
import um.library.poi.Array.ArrayType;
import um.library.poi.Book;
import um.library.poi.Matrix;
import um.library.xml.LoadFromXML;


public class DownloadedInfoFile2ExcelFile_OquareBasicMetrics {

	@SuppressWarnings("rawtypes")
	private static final Class MAIN_CLASS = OquareBasicMetrics.class;
	
	static Matrix generateBasicMetric_Matrix (Book book, CorpusDownloadInformation cdi, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// Create the matrix
		Matrix matrix = new Matrix(book, MAIN_CLASS.getSimpleName());
		// Create the titled
		Array titles = generateBasicMetric_TitledRow();
		matrix.add(removeGetPrefixAndAddBlankCamelCaseFromArray(titles));
		// Create the rows with oquare results
		for ( OntologyVersionDownloadInformation v : cdi.getSuccessesful() ) {
			Oquare metricsValues = (Oquare) LoadFromXML.file2obj(Oquare.class, new File(v.getLocalPath()));
			Array row = generateBasicMetric_Row(v, titles, metricsValues.getOquareBasicMetrics(), mapDisplayLabels);
			matrix.add(row);
		}
		return matrix;
	}
	
	private static Array generateBasicMetric_TitledRow() {
		Array rowTitles = new Array(ArrayType.ROW);
		rowTitles.add("Ontology name");
		rowTitles.add("Id global");
		rowTitles.add("Id version");
		rowTitles.add("Display label");
		rowTitles.add("Year");
		rowTitles.add("Month");
		rowTitles.add("Day");
		rowTitles.add("Hour");
		for ( String currentMethod : getMethods(MAIN_CLASS)) {
			rowTitles.add(currentMethod);	
		}
		return rowTitles;
	}
	
	private static Array generateBasicMetric_Row(OntologyVersionDownloadInformation ovdi, Array titles, OquareBasicMetrics metaMetricsValues, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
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
		for ( int i = 8; i < titles.size(); i++ ) {
			Object currentMethod = titles.get(i);
			@SuppressWarnings("unchecked")
			Method getMethod = MAIN_CLASS.getMethod(currentMethod.toString());
			row.add(getMethod.invoke(metaMetricsValues).toString());
		}
		return row;
	}
	
	@SuppressWarnings("rawtypes")
	private static List<String> getMethods (Class classToExtractMethods ) {
		LinkedList<String> methods = new LinkedList<String>();
		for ( Method m : classToExtractMethods.getMethods() ) {
			if ( (m.getName().startsWith("get") ) && (m.getName().compareTo("getClass") != 0 ) ) {
				methods.add(m.getName());
			}
		}
		return methods;
	}

	static Array removeGetPrefixAndAddBlankCamelCaseFromArray (Array array) {
		Array arrayCopy = new Array(array.getType());
		for ( Object currentCell : array ) {
			String currentCellString = currentCell.toString().replaceFirst("get", "");
			String newCellString = "";
			for ( int i = 0; i<(currentCellString.length()-1); i++ ) {
				Character c1 = currentCellString.charAt(i);
				Character c2 = currentCellString.charAt(i+1);
				newCellString += c1;
				if ( (Character.isLowerCase(c1)) && (Character.isUpperCase(c2)) ) {
					newCellString += " ";
				}
				if ( i == (currentCellString.length()-2) ) {
					newCellString += c2;
				}
			}
 			arrayCopy.add(newCellString);
		}
		return arrayCopy;
	}
	
}
