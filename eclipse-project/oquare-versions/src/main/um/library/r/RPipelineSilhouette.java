package um.library.r;

import java.util.ArrayList;

import org.rosuda.REngine.REXP;
import org.rosuda.REngine.REXPMismatchException;

import um.library.r.connector.RUtils;
import um.library.r.connector.RemoteRConnector;
import um.oquare.versions.tools.IOManager;

public class RPipelineSilhouette implements IRPipeline {
	private final String silhouetteRFile = "resources/Silhouette-OQuaREmetrics.R";
	private RUtils rUtils = RUtils.INSTANCE;
	private RemoteRConnector rConnector = null;
	
	@Override
	public void run() throws RuntimeException {
		if (rConnector == null || !rConnector.isConnected()) {
			throw new RuntimeException("RPipelineSilhouette - No R connection defined yet");
		}
		System.out.println("RPipelineSilhouette - Silhuette analysis");
		exportImages();
	}

	private void exportImages() {
		String preloadedVariables = "mainDir=\"" + rUtils.R_TMP_MAIN_DIR + "\";"
				+ "subDir=\"" + rUtils.R_TMP_SUB_DIR + "\";";
		rConnector.voidEval(preloadedVariables);
		System.out.println("Silhouette file:");
		rConnector.voidEval(rConnector.rFileToString(silhouetteRFile));
		REXP imgFilesSilREXP = rConnector.eval(rUtils.R_SILHOUETTE_IMGS);
		try {
			String remotePath = rUtils.R_TMP_MAIN_DIR + "/"
					+ rUtils.R_TMP_SUB_DIR + "/";
			String currentDir = IOManager.createDir(rUtils.getROutputDirectory(), rUtils.R_SILHOUETTE_DIR);
			String[] imgFiles = imgFilesSilREXP.asStrings();
			
			for (String fileName : imgFiles) {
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
