package um.oquare.versions;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareMetrics;
import um.library.poi.Array;
import um.library.poi.Array.ArrayType;
import um.library.poi.Book;
import um.library.poi.Matrix;
import um.library.xml.LoadFromXML;

public class DownloadedInfoFile2ExcelFile_OquareMetrics {

	@SuppressWarnings("rawtypes")
	private static final Class MAIN_CLASS = OquareMetrics.class;
	
	static Matrix generateOquareMetric_Matrix (Book book, CorpusDownloadInformation cdi, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// Create the matrix
		Matrix matrix = new Matrix(book, MAIN_CLASS.getSimpleName());
		// Create the titled
		Array titles = generateOquareMetric_TitledRow();
		matrix.add(removeGetPrefixFromArray(titles));
		// Create the rows with oquare results
		for ( OntologyVersionDownloadInformation v : cdi.getSuccessesful() ) {
			Oquare metricsValues = (Oquare) LoadFromXML.file2obj(Oquare.class, new File(v.getLocalPath()));
			Array row = generateOquareMetric_Row(v, titles, metricsValues.getOquareMetrics(), mapDisplayLabels);
			matrix.add(row);
		}
		return matrix;
	}
	
	private static Array generateOquareMetric_TitledRow() {
		Array rowTitles = new Array(ArrayType.ROW);
		rowTitles.add("Ontology name");
		rowTitles.add("Id global");
		rowTitles.add("Id version");
		rowTitles.add("Display label");
		rowTitles.add("Year");
		rowTitles.add("Month");
		rowTitles.add("Day");
		rowTitles.add("Hour");
		// Ordenamos los métodos
		List<String> oquareMetricsNames = getMethods(MAIN_CLASS);
		Collections.sort(oquareMetricsNames);
		// Lo añadimos como títulos
		for ( String currentMethod : oquareMetricsNames) {
			rowTitles.add(currentMethod);	
		}
		return rowTitles;
	}
	
	private static Array generateOquareMetric_Row(OntologyVersionDownloadInformation ovdi, Array titles, OquareMetrics oquareMetricsValues, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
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
			row.add(getMethod.invoke(oquareMetricsValues).toString());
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
	
	private static Array removeGetPrefixFromArray (Array array) {
		Array arrayCopy = new Array(array.getType());
		for ( Object currentCell : array ) {
			arrayCopy.add(currentCell.toString().replaceFirst("get", ""));
		}
		return arrayCopy;
	}
	
}
