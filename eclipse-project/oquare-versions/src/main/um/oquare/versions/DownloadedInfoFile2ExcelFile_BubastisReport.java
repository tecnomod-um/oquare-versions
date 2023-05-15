package um.oquare.versions;

import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.gwt.shared.oquare.model.BubastisReport;
import um.gwt.shared.oquare.model.BubastisReport2Ontologies;
import um.library.poi.Array;
import um.library.poi.Array.ArrayType;
import um.library.poi.Book;
import um.library.poi.Matrix;


public class DownloadedInfoFile2ExcelFile_BubastisReport {

	@SuppressWarnings("rawtypes")
	private static final Class MAIN_CLASS = BubastisReport.class;
	
	static Matrix generateBubastisReport_Matrix (Book book, BubastisReport bubastisReport, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws JAXBException, SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// Create the matrix
		Matrix matrix = new Matrix(book, MAIN_CLASS.getSimpleName());
		// Create the titled
		Array titles = generateBubastisReport_TitledRow();
		matrix.add(DownloadedInfoFile2ExcelFile_OquareBasicMetrics.removeGetPrefixAndAddBlankCamelCaseFromArray(titles));
		
		// Sort the resports
		Collections.sort(bubastisReport.getReports(), new Comparator<BubastisReport2Ontologies>() {
			@Override
			public int compare(BubastisReport2Ontologies o1, BubastisReport2Ontologies o2) {
				return o1.getOntology1().getOntologyInformation().getOntologyVersion().getDate().compareTo(o2.getOntology1().getOntologyInformation().getOntologyVersion().getDate());
			}
		});
		
		// Create the rows with oquare results
		for ( BubastisReport2Ontologies br : bubastisReport.getReports() ) {
			Array row = generateBubastisReport_Row(br, mapDisplayLabels);
			matrix.add(row);
		}
		return matrix;
	}
	
	private static Array generateBubastisReport_TitledRow() {
		Array rowTitles = new Array(ArrayType.ROW);
		rowTitles.add("Ontology name");
		rowTitles.add("Id global");
		rowTitles.add("Version 1 - Id version");
		rowTitles.add("Version 1 - Display label");
		rowTitles.add("Version 1 - Year");
		rowTitles.add("Version 1 - Month");
		rowTitles.add("Version 1 - Day");
		rowTitles.add("Version 1 - Hour");
		rowTitles.add("Version 2 - Id version");
		rowTitles.add("Version 2 - Display label");
		rowTitles.add("Version 2 - Year");
		rowTitles.add("Version 2 - Month");
		rowTitles.add("Version 2 - Day");
		rowTitles.add("Version 2 - Hour");
		rowTitles.add("numberNewClasses");
		rowTitles.add("numberChangedClasses");
		rowTitles.add("numberDeletedClasses");
		return rowTitles;
	}
	
	private static Array generateBubastisReport_Row(BubastisReport2Ontologies br2ont, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
		Array row = new Array(ArrayType.ROW);
		row.add(br2ont.getOntology1().getOntologyInformation().getOntologyVersion().getName());
		row.add(br2ont.getOntology1().getOntologyInformation().getOntologyVersion().getIdGlobal());
		
		row.add("v."+br2ont.getOntology1().getOntologyInformation().getOntologyVersion().getIdVersion());
		if ( getDisplayLabel(br2ont.getOntology1().getOntologyInformation(), mapDisplayLabels) != null ) {
			row.add(getDisplayLabel(br2ont.getOntology1().getOntologyInformation(), mapDisplayLabels));
		}
		else {
			row.add("---");
		}
		Calendar cal1 = Calendar.getInstance();
		cal1.setTime(br2ont.getOntology1().getOntologyInformation().getOntologyVersion().getDate());
		row.add(cal1.get(Calendar.YEAR));
		row.add(cal1.get(Calendar.MONTH)+1);
		row.add(cal1.get(Calendar.DAY_OF_MONTH));
		SimpleDateFormat df = new SimpleDateFormat("hh:mm:ss");
		row.add(df.format(cal1.getTime()));

		row.add("v."+br2ont.getOntology2().getOntologyInformation().getOntologyVersion().getIdVersion());
		if ( getDisplayLabel(br2ont.getOntology2().getOntologyInformation(), mapDisplayLabels) != null ) {
			row.add(getDisplayLabel(br2ont.getOntology2().getOntologyInformation(), mapDisplayLabels));
		}
		else {
			row.add("---");
		}
		Calendar cal2 = Calendar.getInstance();
		cal2.setTime(br2ont.getOntology2().getOntologyInformation().getOntologyVersion().getDate());
		row.add(cal2.get(Calendar.YEAR));
		row.add(cal2.get(Calendar.MONTH)+1);
		row.add(cal2.get(Calendar.DAY_OF_MONTH));
		row.add(df.format(cal2.getTime()));

		row.add(br2ont.getBubastisDiffSummary().getNumberNewClasses());
		row.add(br2ont.getBubastisDiffSummary().getNumberChangedClasses());
		row.add(br2ont.getBubastisDiffSummary().getNumberDeletedClasses());
		return row;
	}
	
	private static Integer getDisplayLabel (OntologyVersionDownloadInformation ovdi, Map<OntologyVersionDownloadInformation, Integer> mapDisplayLabels) {
		Comparator<OntologyVersionDownloadInformation> comp = new Comparator<OntologyVersionDownloadInformation>() {
			@Override
			public int compare(OntologyVersionDownloadInformation o1, OntologyVersionDownloadInformation o2) {
				if ( o1.getOntologyVersion().getIdGlobal().compareTo(o2.getOntologyVersion().getIdGlobal()) == 0 ) {
					if ( o1.getOntologyVersion().getIdVersion().compareTo(o2.getOntologyVersion().getIdVersion()) == 0 ) {
						if ( o1.getOntologyVersion().getName().compareTo(o2.getOntologyVersion().getName()) == 0 ) {
							if ( o1.getOntologyVersion().getUrl().compareTo(o2.getOntologyVersion().getUrl()) == 0 ) {
								if ( o1.getOntologyVersion().getFormat().compareTo(o2.getOntologyVersion().getFormat()) == 0 ) {
									if ( o1.getOntologyVersion().getDate().compareTo(o2.getOntologyVersion().getDate()) == 0 ) {
										return 0;
									}
								}
							}
						}
					}
				}
				return -1;
			}
		};
		for ( OntologyVersionDownloadInformation currentVersionSearching : mapDisplayLabels.keySet() ) {
			if ( comp.compare(ovdi, currentVersionSearching) == 0 ) {
				return mapDisplayLabels.get(currentVersionSearching);
			}
		}
		return null;
	}
	
}
