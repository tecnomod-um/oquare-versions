package um.oquare.versions.corpus.info;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CorpusInfo_Sourceforge3 extends CorpusInfo {

	private String url;
	
	@SuppressWarnings("unused")
	private CorpusInfo_Sourceforge3() {
		super();
	}
	
	public CorpusInfo_Sourceforge3(String globalId, String name, String format, String url) {
		super(globalId, name, format);
		setUrl(url);
	}
	
	@XmlElement
	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}
	
}
