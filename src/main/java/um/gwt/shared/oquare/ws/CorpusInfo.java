package um.gwt.shared.oquare.ws;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CorpusInfo implements Serializable {

	private static final long serialVersionUID = -7546831712433944449L;
	
	private List<VersionInfo> versions;
	
	public CorpusInfo () {
		this.setVersions(new ArrayList<VersionInfo>());
	}
	
	public CorpusInfo(List<VersionInfo> versions) {
		this();
		setVersions(versions);
	}

	// GETTERS AND SETTERS
	
	@XmlElement
	public List<VersionInfo> getVersions() {
		return versions;
	}
	
	public void setVersions(List<VersionInfo> versions) {
		this.versions = versions;
	}
	
	public void addVersions(VersionInfo versionInfo) {
		versions.add(versionInfo);
	}
	
}
