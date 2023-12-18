package um.oquare.versions.corpus.info;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSeeAlso;

@XmlRootElement
@XmlSeeAlso ({CorpusInfo_BioPortal.class, CorpusInfo_Sourceforge1.class, CorpusInfo_Sourceforge3.class})
public abstract class CorpusInfo {

	private String globalId;
	private String name;
	private String format;
	
	protected CorpusInfo () {
	}
	
	public CorpusInfo(String globalId, String name, String format) {
		setGlobalId(globalId);
		setName(name);setFormat(format);
	}
	
	// GETTERS AND SETTERS
	
	@XmlAttribute
	public String getGlobalId() {
		return globalId;
	}
	
	public void setGlobalId(String globalId) {
		this.globalId = globalId;
	}
	
	@XmlElement
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@XmlElement
	public String getFormat() {
		return format;
	}
	
	public void setFormat(String format) {
		this.format = format;
	}
	
}
