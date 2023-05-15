package um.oquare.versions.corpus.info;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class CorpusInfo_BioPortal extends CorpusInfo {

	@SuppressWarnings("unused")
	private CorpusInfo_BioPortal() {
		super();
	}
	
	public CorpusInfo_BioPortal(String globalId, String name, String format) {
		super(globalId, name, format);
	}
	
}
