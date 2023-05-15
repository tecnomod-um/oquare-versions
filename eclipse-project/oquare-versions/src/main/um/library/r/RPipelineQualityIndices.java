package um.library.r;

import java.util.ArrayList;

import org.rosuda.REngine.REXP;
import org.rosuda.REngine.REXPMismatchException;

import um.library.r.connector.RUtils;
import um.library.r.connector.RemoteRConnector;
import um.oquare.versions.tools.IOManager;

public class RPipelineQualityIndices implements IRPipeline {
	
	private final String qualityIndicesRFile = "resources/OQuaREmetrics-QualityIndices-Clusters.R";
	// Variables: mainDir, subDir
	private final String qualityIndicesImagesRFile = "resources/OQuaREmetrics-QualityIndices-Clusters-Images.R";
	private RUtils rUtils = RUtils.INSTANCE;
	private RemoteRConnector rConnector = null;
	private String framesRFile;
	
	RPipelineQualityIndices(String framesRFile) {
		this.framesRFile = "C:\\Users\\Neo\\workspace-jee\\oquare-versions\\eclipse-project\\oquare-versions\\test\\workspace\\02_workbench\\R-analysis\\ontoMetrics.R";
		this.framesRFile = this.framesRFile.replace("\\", "/");
//		this.framesRFile = framesRFile.replace("\\", "/"); //TODO descomentar y quitar lo de arriba para la versión final
	}

	@Override
	public void run() throws RuntimeException {
		if (rConnector == null || !rConnector.isConnected()) {
			throw new RuntimeException("RPipelineQualityIndices - No R connection defined yet");
		}
		System.out.println("RPipelineStabilityIndex - Quality Indices analysis");
		rConnector.voidEval(rConnector.rFileToString(framesRFile));
		rConnector.voidEval(rConnector.rFileToString(qualityIndicesRFile));
		exportImages();
		rConnector = null;
	}

	private void exportImages() {
		String preloadedVariables = "mainDir=\"" + rUtils.R_TMP_MAIN_DIR + "\";"
				+ "subDir=\"" + rUtils.R_TMP_SUB_DIR + "\";";
		rConnector.voidEval(preloadedVariables);
		rConnector.voidEval(rConnector.rFileToString(qualityIndicesImagesRFile));
//		REXP imgFilesIndREXP = rConnector.eval(rUtils.R_QUALITY_INDICES_GRAF_IND);
		REXP imgFilesGlobalREXP = rConnector.eval(rUtils.R_QUALITY_INDICES_GRAF_GLOBAL);
//		REXP imgFilesMtrREXP = rConnector.eval(rUtils.R_QUALITY_INDICES_GRAF_MTR);
		try {
			String remotePath = rUtils.R_TMP_MAIN_DIR + "/"
					+ rUtils.R_TMP_SUB_DIR + "/";
			String currentDir = IOManager.createDir(rUtils.getROutputDirectory(), rUtils.R_QUALITY_INDICES_DIR);
//			String[] imgFilesInd = imgFilesIndREXP.asStrings(); //TODO quitar comments para la version final
			String[] imgFilesGlobal = imgFilesGlobalREXP.asStrings();
//			String[] imgFilesMtr = imgFilesMtrREXP.asStrings();
			ArrayList<String> allImgFiles = new ArrayList<String>();
//			for (String str : imgFilesInd)
//				allImgFiles.add(str);
			for (String str : imgFilesGlobal)
				allImgFiles.add(str);
//			for (String str : imgFilesMtr)
//				allImgFiles.add(str);
			
			for (String fileName : allImgFiles) {
				String filePath = remotePath + fileName;
				byte[] plotAsByteArray = rConnector.getRemoteFile(filePath);
				IOManager.writeData(currentDir, fileName, plotAsByteArray);
			}
		} catch (REXPMismatchException e) {
			e.printStackTrace();
			System.exit(1);
		}
	}

	@Override
	public void setRemoteRConnector(RemoteRConnector rConnector) {
		this.rConnector = rConnector;
	}

}
