package um.library.r;

import um.gwt.shared.oquare.model.Oquare;
import um.library.r.connector.RUtils;
import um.library.r.connector.RemoteRConnector;

public class RPipeline {
	private String framesRFile = null;
	private String dataPath = null;
	private RemoteRConnector rConnector = null;
	
	public RPipeline(String dataPath, String framesRFile) {
		this.framesRFile = framesRFile;
		this.dataPath = dataPath;
		rConnector = RemoteRConnector.getInstance("155.54.239.154", 8890);
	}

	//IRPipeline order execution is important!!
	public void run() {
		System.out.println("RPipeline - running pipeline");
		rConnector.start();
		IRPipeline stabilityIndex = new RPipelineStabilityIndex(dataPath, framesRFile);
		IRPipeline qualityIndices = new RPipelineQualityIndices(framesRFile);
		IRPipeline silhouette = new RPipelineSilhouette();
		
		stabilityIndex.setRemoteRConnector(rConnector);
		qualityIndices.setRemoteRConnector(rConnector);
		silhouette.setRemoteRConnector(rConnector);
		
		stabilityIndex.run();
		rConnector.voidEval(RUtils.INSTANCE.R_CMD_CLEAR_WORKSPACE);
//		qualityIndices.run();
		//Do not clear workspace, quality indices variables are used in silhouette analysis
//		silhouette.run();
		rConnector.end();
		RemoteRConnector.destroy();
		System.out.println("RPipeline - pipeline run successfully");
	}

}
