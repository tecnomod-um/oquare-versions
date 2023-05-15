package um.library.r;

import um.library.r.connector.RemoteRConnector;

public interface IRPipeline {
	public void run() throws RuntimeException;
	public void setRemoteRConnector(RemoteRConnector rConnector);
}
