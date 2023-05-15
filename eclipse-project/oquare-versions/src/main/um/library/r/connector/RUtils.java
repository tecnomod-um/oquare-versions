package um.library.r.connector;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class RUtils {
	public static final RUtils INSTANCE = new RUtils();
	public final String R_TMP_MAIN_DIR = "/tmp";
	public final String R_TMP_SUB_DIR = "r-tmp";
	public final String R_STABILITY_INDEX_DIR = "StabilityIndex";
	public final String R_STABILITY_INDEX_RESULTS_DIR = "OquareResults";
	public final String R_STABILITY_INDEX_IMGS = "listaFiguras";
	
	public final String R_QUALITY_INDICES_DIR = "QualityIndices";
	public final String R_QUALITY_INDICES_GRAF_IND = "listaFigurasGrafInd";
	public final String R_QUALITY_INDICES_GRAF_GLOBAL = "listaFigurasGrafGlobal";
	public final String R_QUALITY_INDICES_GRAF_MTR = "listaFigurasGrafMtr";
	
	public final String R_SILHOUETTE_DIR = "Silhouette";
	public final String R_SILHOUETTE_IMGS = "listaFigurasSil";
	
	public final String R_CMD_CLEAR_WORKSPACE = "rm(list=ls())";
	private String R_OUTPUT_DIRECTORY = null; // Force using setter and getter for this variable
	
	private RUtils() {}
	
	public void setROutputDirectory(String directory) {
		R_OUTPUT_DIRECTORY = directory;
	}
	
	public String getROutputDirectory() {
		if (R_OUTPUT_DIRECTORY == null) {
			System.err.println("No output directory for R analysis defined!!");
			System.exit(1);
		}
		return R_OUTPUT_DIRECTORY;
	}
}
