package um.oquare.versions.corpus.info;

import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

/*import um.corpus.Corpus;
import um.corpus.scraper.BioPortal;
import um.corpus.scraper.OntologyScraper;
import um.corpus.scraper.Sourceforge1;
import um.corpus.scraper.Sourceforge3;*/
import um.gwt.shared.corpusgen.ontology.Ontology;
import um.gwt.shared.corpusgen.ontology.OntologyVersion;
import um.library.xml.SaveAsXML;

@XmlRootElement
public class CorpusInfoList {

	private LinkedList<CorpusInfo> corpusList;

	public CorpusInfoList() {
		this.corpusList = new LinkedList<CorpusInfo>();
	}

	@XmlElement
	public LinkedList<CorpusInfo> getCorpusList() {
		return corpusList;
	}

	public void setCorpusList(LinkedList<CorpusInfo> corpusList) {
		this.corpusList = corpusList;
	}

	// OTHER METHODS

	/**
	 * For each ontology create an scraper and obtain information of the corpus
	 * 
	 * @return xml with the corpus information
	 * @throws Exception 
	 */
	public void createCorpusXMLFiles(File outputDir) throws Exception {

		// STEP 1: preconditions
		if ((outputDir.exists()) && (!outputDir.isDirectory())) {
			throw new IllegalStateException(
					"The output dir exist and is not a directory ("
							+ outputDir.getAbsolutePath() + ").");
		} else if (!outputDir.exists()) {
			if (!outputDir.mkdir()) {
				throw new IllegalStateException("The output dir \""
						+ outputDir.getAbsolutePath()
						+ "\" could not been created.");
			}
		}

		// STEP 2:
		for (CorpusInfo sfci : getCorpusList()) {

			// STEP 2.1: create the scraper
			/*OntologyScraper s = null;
			
			if ( sfci instanceof CorpusInfo_Sourceforge1 ) {
				s = new Sourceforge1(((CorpusInfo_Sourceforge1)sfci).getUrl(), sfci.getGlobalId(), sfci.getName(), sfci.getFormat());
			}
			else if ( sfci instanceof CorpusInfo_Sourceforge3 ) {
				s = new Sourceforge3(((CorpusInfo_Sourceforge3)sfci).getUrl(), sfci.getGlobalId(), sfci.getName(), sfci.getFormat());
			}
			else if ( sfci instanceof CorpusInfo_BioPortal ) {
				s = new BioPortal(sfci.getGlobalId());
			}
			else {
				throw new Exception ("Error: scrapper no reconocido.");
			}

			// STEP 2.2: obtain the ontology versions from the scraper
			List<OntologyVersion> ov = s.retrieveOntologyVersions();

			// STEP 2.3: create the ontology object and add the versions
			Ontology o = new Ontology();
			o.getVersions().addAll(ov);

			// STEP 2.4: create the corpus with the retrieved ontology and its
			// versions
			Corpus c = new Corpus();
			c.getOntologies().add(o);

			// STEP 2.5: save the corpus
			//String globalId3Chars = sfci.getGlobalId();
			//for ( int i = 0; i < (3-sfci.getGlobalId().length()); i++) {
			//	globalId3Chars = "0"+globalId3Chars;
			//}			
			File outputFile = new File(outputDir.getAbsolutePath()+ File.separator + "corpus_" + sfci.getGlobalId() + "_"+ sfci.getName().replace(" ", "").trim() + ".xml");
			SaveAsXML.obj2file(c, outputFile);

			// STEP 2.6: register in the log
			Logger.getAnonymousLogger().info("Retrieved " + ov.size() + " versions of the ontology \""+ sfci.getName() + "\" ("+ outputFile.getAbsolutePath() + ").");
			*/
		}

	}

}
