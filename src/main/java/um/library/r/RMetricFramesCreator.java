package um.library.r;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.xml.bind.JAXBException;

import um.gwt.shared.oquare.model.Oquare;
import um.gwt.shared.oquare.model.OquareMetrics;
import um.gwt.shared.oquare.ws.CorpusInfo;
import um.gwt.shared.oquare.ws.VersionInfo;
import um.library.xml.LoadFromXML;
/**
 * This class is in charge of transforming a directory 03_output format specified in RESULT_DIR_PATH
 * to generate an output .R script in the path OUTPUT_FILE_PATH
 */
public class RMetricFramesCreator {
	// private static String RESULT_PATH =
	// "resources/nuevo/oquareResult_ANAEETHES.xml";

	private String dataPath;
	private String outputRFile;
	private static String RESULT_PATTERN = "^oquareResult_.*$";
	private static String CORPUS_INFO_FILENAME = "^ontologyInfo.xml$";

	private LinkedList<Oquare> oquareList;
	private LinkedList<CorpusInfo> corpusInfoList;
	private int totalElements = 0;
	private HashMap<String, LinkedList<Double>> decimalMap; // Output double
															// values
	private HashMap<String, LinkedList<String>> stringMap; // Output string
															// variables

	public RMetricFramesCreator(String dataPath, String outputRFile) {
		this.dataPath = dataPath;
		this.outputRFile = outputRFile;
		decimalMap = new HashMap<String, LinkedList<Double>>();
		stringMap = new HashMap<String, LinkedList<String>>();
		oquareList = new LinkedList<Oquare>();
		corpusInfoList = new LinkedList<CorpusInfo>();
	}

	private void searchDirectory(File directory) throws IOException {
		if (directory.isDirectory()) {
			try {
				search(directory);
			} catch (JAXBException e) {
				e.printStackTrace();
			}
		} else {
			throw new RuntimeException("RGenerator - Failed: '" + directory.getAbsoluteFile() + "' is not a directory!");
		}

		int oquareListSize = oquareList.size();
		int corpusInfoListSize = corpusInfoList.size();
		if (oquareListSize != corpusInfoListSize) {
			System.err.println("The number of result files (" + oquareListSize + ")"
					+ " does not match with the number of ontologyInfo.xml files " + "(" + corpusInfoListSize + ")");
			System.exit(1);
//			return;
		}
		totalElements = oquareListSize;
		System.out.println("RMetricFramesCreator - Ontologies loaded: " + totalElements);
	}
	/* This searches the oquareResult and corpusInfo files, then add them to the oquareList.
	 * Next, they are added to the oquareList and corpusInfoList variables respectively.
	 */
	private void search(File file) throws JAXBException, IOException {
		if (file.isDirectory()) {
			// do you have permission to read this directory?
			if (file.canRead()) {
				for (File temp : file.listFiles()) {
					if (temp.isDirectory()) {
						search(temp);
					} else {
						if (temp.getName().matches(RESULT_PATTERN)) {
							Oquare oquareResult = (Oquare) LoadFromXML.file2obj(Oquare.class, temp.getAbsoluteFile());
							oquareList.addLast(oquareResult);
						} else if (temp.getName().matches(CORPUS_INFO_FILENAME)) {
							CorpusInfo corpusInfo = (CorpusInfo) LoadFromXML.file2obj(CorpusInfo.class,
									temp.getAbsoluteFile());
							corpusInfoList.addLast(corpusInfo);
						}
					}
				}
			} else {
				throw new RuntimeException("RGenerator - Failed: '" + file.getAbsoluteFile() + "' Permission Denied");
			}
		}
	}

	private void addDoubleToMap(String key, Double value) {
		LinkedList<Double> list = decimalMap.get(key);
		if (list == null) {
			list = new LinkedList<Double>();
			decimalMap.put(key, list);
		}
		list.add(value);
	}

	private void addStringToMap(String key, String value) {
		LinkedList<String> list = stringMap.get(key);
		if (list == null) {
			list = new LinkedList<String>();
			stringMap.put(key, list);
		}
		list.add(value);
	}
	
	private String remove(String var) {
		return "rm("+ var + ")" + System.lineSeparator();
	}

	private void extractInfo() {
		for (int i = 0; i < totalElements; i++) {
			// Using .get(0) as I know that at this moment ontologyInfo.xml
			// has only 1 version per corpusInfo
			VersionInfo versions = corpusInfoList.get(i).getVersions().get(0);
			addStringToMap(KeyMapHelper.ID, String.valueOf(versions.getId()));
			addStringToMap(KeyMapHelper.DESCRIPTION, versions.getDescription());

			Oquare oquare = oquareList.get(i);
			// frame_raw: Raw metric values
			OquareMetrics rawMetrics = oquare.getOquareMetrics();
			addDoubleToMap(KeyMapHelper.ANONTO, rawMetrics.getANOnto());
			addDoubleToMap(KeyMapHelper.ARONTO, rawMetrics.getAROnto());
			addDoubleToMap(KeyMapHelper.CBOONTO, rawMetrics.getCBOOnto());
			addDoubleToMap(KeyMapHelper.CBONTO2, rawMetrics.getCBOnto2());
			addDoubleToMap(KeyMapHelper.CRONTO, rawMetrics.getCROnto());
			addDoubleToMap(KeyMapHelper.DITONTO, rawMetrics.getDITOnto());
			addDoubleToMap(KeyMapHelper.INRONTO, rawMetrics.getINROnto());
			addDoubleToMap(KeyMapHelper.LCOMONTO, rawMetrics.getLCOMOnto());
			addDoubleToMap(KeyMapHelper.NACONTO, rawMetrics.getNACOnto());
			addDoubleToMap(KeyMapHelper.NOCONTO, rawMetrics.getNOCOnto());
			addDoubleToMap(KeyMapHelper.NOMONTO, rawMetrics.getNOMOnto());
			addDoubleToMap(KeyMapHelper.PONTO, rawMetrics.getPOnto());
			addDoubleToMap(KeyMapHelper.PRONTO, rawMetrics.getPROnto());
			addDoubleToMap(KeyMapHelper.RFCONTO, rawMetrics.getRFCOnto());
			addDoubleToMap(KeyMapHelper.RRONTO, rawMetrics.getRROnto());
			addDoubleToMap(KeyMapHelper.TMONTO, rawMetrics.getTMOnto());
			addDoubleToMap(KeyMapHelper.TMONTO2, rawMetrics.getTMOnto2());
			addDoubleToMap(KeyMapHelper.WMCONTO, rawMetrics.getWMCOnto());
			addDoubleToMap(KeyMapHelper.WMCONTO2, rawMetrics.getWMCOnto2());

			// frame_static: Scaled metric values
			OquareMetrics scaledMetrics = oquare.getOquareMetricsScaled();
			addDoubleToMap(KeyMapHelper.SCALED_ANONTO, scaledMetrics.getANOnto());
			addDoubleToMap(KeyMapHelper.SCALED_ARONTO, scaledMetrics.getAROnto());
			addDoubleToMap(KeyMapHelper.SCALED_CBOONTO, scaledMetrics.getCBOOnto());
			addDoubleToMap(KeyMapHelper.SCALED_CBONTO2, scaledMetrics.getCBOnto2());
			addDoubleToMap(KeyMapHelper.SCALED_CRONTO, scaledMetrics.getCROnto());
			addDoubleToMap(KeyMapHelper.SCALED_DITONTO, scaledMetrics.getDITOnto());
			addDoubleToMap(KeyMapHelper.SCALED_INRONTO, scaledMetrics.getINROnto());
			addDoubleToMap(KeyMapHelper.SCALED_LCOMONTO, scaledMetrics.getLCOMOnto());
			addDoubleToMap(KeyMapHelper.SCALED_NACONTO, scaledMetrics.getNACOnto());
			addDoubleToMap(KeyMapHelper.SCALED_NOCONTO, scaledMetrics.getNOCOnto());
			addDoubleToMap(KeyMapHelper.SCALED_NOMONTO, scaledMetrics.getNOMOnto());
			addDoubleToMap(KeyMapHelper.SCALED_PONTO, scaledMetrics.getPOnto());
			addDoubleToMap(KeyMapHelper.SCALED_PRONTO, scaledMetrics.getPROnto());
			addDoubleToMap(KeyMapHelper.SCALED_RFCONTO, scaledMetrics.getRFCOnto());
			addDoubleToMap(KeyMapHelper.SCALED_RRONTO, scaledMetrics.getRROnto());
			addDoubleToMap(KeyMapHelper.SCALED_TMONTO, scaledMetrics.getTMOnto());
			addDoubleToMap(KeyMapHelper.SCALED_TMONTO2, scaledMetrics.getTMOnto2());
			addDoubleToMap(KeyMapHelper.SCALED_WMCONTO, scaledMetrics.getWMCOnto());
			addDoubleToMap(KeyMapHelper.SCALED_WMCONTO2, scaledMetrics.getWMCOnto2());
		}
	}

	private String dumpFile() throws IOException {
		//Careful, maps include both RAW and SCALED keys
		SortedSet<String> keys = new TreeSet<>(decimalMap.keySet());
		LinkedList<String> rawMetrics = new LinkedList<>();
		LinkedList<String> scaledMetrics = new LinkedList<>();
		for (String metric : keys) {
			if (!metric.contains("scaled_")) { // RAW KEYS
				rawMetrics.addLast(metric);
			} else { // SCALED KEYS
				scaledMetrics.addLast(metric);
			}
		}
		//This appends the values with double quotes:  c("1","ad","5")
		StringRLineGenerator strRLine = new StringRLineGenerator(totalElements);
		//This appends the values without double quotes:  c(1,1.02,5)
		DecimalRLineGenerator deciRline = new DecimalRLineGenerator(totalElements);
		BufferedWriter writer = new BufferedWriter(new FileWriter(outputRFile));
		/*
		 * EXPORTING RAW VALUES
		 */
		// ID and DESCRIPTION are wrote manually, so keep the same format file
		// If not written manually, the order in the file would be: DESCRIPTION - ID
		String IdRLine = strRLine.metricRLine(KeyMapHelper.ID, stringMap.get(KeyMapHelper.ID));
		String DescriptionRLine = strRLine.metricRLine(KeyMapHelper.DESCRIPTION,
				stringMap.get(KeyMapHelper.DESCRIPTION));
		writer.write(IdRLine);
		writer.write(DescriptionRLine);
		for (String rawMetric : rawMetrics) {
			writer.write(deciRline.metricRLine(rawMetric, decimalMap.get(rawMetric)));
		}
		rawMetrics.addFirst(KeyMapHelper.DESCRIPTION);
		rawMetrics.addFirst(KeyMapHelper.ID);
		writer.write(deciRline.dataFrameRLine("frame_raw", rawMetrics));
		writer.write(System.lineSeparator());
		/*
		 * EXPORTING SCALED VALUES
		 */
		writer.write(IdRLine);
		writer.write(DescriptionRLine);
		for (String scaledMetric : scaledMetrics) {
			// Removing scaled_ so that it works in the statistician's script
			String outputKey = scaledMetric.replace("scaled_", "");
			writer.write(deciRline.metricRLine(outputKey, decimalMap.get(scaledMetric)));
		}
		scaledMetrics.addFirst(KeyMapHelper.DESCRIPTION);
		scaledMetrics.addFirst(KeyMapHelper.ID);
		writer.write(deciRline.dataFrameRLine("frame_static", scaledMetrics));
		writer.write(System.lineSeparator());
		
		// Delete some variables that we won't use, as the information is
		// inside frame_raw and frame_static
		for (String meric : rawMetrics) { // map includes Id and Description
			writer.write(remove(meric));
		}
		writer.close();

		return outputRFile;
	}

	public String run() {
		try {
			searchDirectory(new File(dataPath));
			extractInfo();
			return dumpFile();
		} catch (IOException e) {
			e.printStackTrace();
			System.exit(1);
		}
		return "";
	}

	public LinkedList<Oquare> getOquareResults() {
		return oquareList;
	}

	public void setOquareResults(LinkedList<Oquare> oquareResults) {
		this.oquareList = oquareResults;
	}

//	public static void main(String[] args) {
//		RGenerator generator = new RGenerator("C:/Users/Neo/Desktop/03_output/", "C:/Users/Neo/Desktop/03_output/oquare.R");
//		System.out.println("Input directory: " + generator.getDataPath());
//		generator.generateRFile();
//	}

	public LinkedList<CorpusInfo> getCorpusInfos() {
		return corpusInfoList;
	}

	public void setCorpusInfos(LinkedList<CorpusInfo> corpusInfos) {
		this.corpusInfoList = corpusInfos;
	}

	public int getTotalElements() {
		return totalElements;
	}

	public void setTotalElements(int totalElements) {
		this.totalElements = totalElements;
	}

	public String getDataPath() {
		return dataPath;
	}

	public void setDataPath(String dataPath) {
		this.dataPath = dataPath;
	}

	public String getOutputRFile() {
		return outputRFile;
	}

	public void setOutputRFile(String outputRFile) {
		this.outputRFile = outputRFile;
	}
}
