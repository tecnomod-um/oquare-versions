package um.oquare.versions;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.astrid.Scale;
import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareScaleConfiguration;
import um.library.poi.Array;
import um.library.poi.Array.ArrayType;
import um.library.poi.Book;
import um.library.poi.Matrix;
import um.library.xml.LoadFromXML;


public class DownloadedInfoFile2ExcelFile_OquareScaleConfiguration {

	@SuppressWarnings("rawtypes")
	private static final Class MAIN_CLASS = OquareScaleConfiguration.class;
	
	static Matrix generateOquareScaleConfiguartion_Matrix (Book book, CorpusDownloadInformation cdi, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// Create the matrix
		Matrix matrix = new Matrix(book, MAIN_CLASS.getSimpleName());
		// Create the titled
		Array titles = null;;		
		// Create the rows with oquare results
		for ( OntologyVersionDownloadInformation v : cdi.getSuccessesful() ) {
			um.gwt.shared.oquare.model.Oquare metricsValues = (Oquare) LoadFromXML.file2obj(Oquare.class, new File(v.getLocalPath()));
			if ( titles == null ) {
				titles = generateOquareScaleConfiguartion_TitledRow(metricsValues.getOquareScaleConfiguration());
				matrix.add(titles);		
			}
			Array row = generateOquareScaleConfiguartion_Row(v, titles, metricsValues.getOquareScaleConfiguration(), mapDisplayLabels);
			matrix.add(row);
		}
		return matrix;
	}
	
	private static Array generateOquareScaleConfiguartion_TitledRow(OquareScaleConfiguration scaleConfiguration) {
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
		List<String> oquareMetricsNames = new ArrayList<String>(scaleConfiguration.getScaleMapByMetrics().keySet());
		Collections.sort(oquareMetricsNames);
		for ( String currentScaleOquareKey : oquareMetricsNames) {
			rowTitles.add(currentScaleOquareKey);	
		}
		return rowTitles;
	}
	
	private static Array generateOquareScaleConfiguartion_Row(OntologyVersionDownloadInformation ovdi, Array titles, OquareScaleConfiguration oquareScaleConfiguration, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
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
			Object currentScaleOquareKey = titles.get(i);
			Scale currentScale = oquareScaleConfiguration.getScaleMapByMetrics().get(currentScaleOquareKey);
			row.add(currentScale);
		}
		return row;
	}
	
}
