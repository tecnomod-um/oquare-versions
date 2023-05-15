package um.oquare.versions;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.logging.Logger;

import javax.xml.bind.JAXBException;

import um.gwt.shared.corpusgen.download.CorpusDownloadInformation;
import um.gwt.shared.corpusgen.ontology.OntologyVersionDownloadInformation;
import um.library.files.FilesManagement;
import um.library.xml.LoadFromXML;

public class DownloadedInfoFile2UrlFilesLinks {

	public static File convert(File inputFile, String orgString,
			String rpcString) throws IOException, JAXBException {

		// CHECK PRECONDITIONS
		if ((((orgString != null) && (rpcString == null)))
				|| (((orgString == null) && (rpcString != null)))) {
			throw new IllegalArgumentException(
					"If \"ogtString\" is not null, \"rpcString\" must be not null too.");
		}

		// STEP 1: check that the file exists and it is a file
		if (!((inputFile.exists()) && (inputFile.isFile()))) {
			throw new IllegalStateException("The file ("
					+ inputFile.getAbsolutePath()
					+ ") does not exist or is not a file.");
		}

		// STEP 2: load the file and create the links to write in the file
		LinkedList<String> links = new LinkedList<String>();
		CorpusDownloadInformation cdi = (CorpusDownloadInformation) LoadFromXML
				.file2obj(CorpusDownloadInformation.class, inputFile);
		for (OntologyVersionDownloadInformation ovdi : cdi.getSuccessesful()) {

			String link = ovdi.getLocalPath();

			// If the replacement is enable, do it
			if ((orgString != null) && (rpcString != null)) {
				link = link.replace(orgString, rpcString);
			}

			// Add the links
			links.add(link);

		}

		// STEP 2: load the file and create the links to write in the file
		// LinkedList<String> links = new LinkedList<String>();
		// BpCorpusInfo bci = BpCorpusInfo.loadXmlFile(inputFile);
		// for (String idOntology : bci.getSuccess_downloadedFiles().keySet()) {
		// for (InfoDownloadedFile idVersionDownloadInfo : bci
		// .getSuccess_downloadedFiles().get(idOntology)) {
		//
		// String link =idVersionDownloadInfo.getFile();
		//
		// // If the replacement is enable, do it
		// if ( (orgString != null ) && (rpcString != null) ){
		// link = link.replace(orgString, rpcString);
		// }
		//
		// // Add the links
		// links.add(link);
		//
		// }
		// }

		// STEP 3: save the file as a plain txt file with the links
		File outputFile = new File(inputFile.getAbsolutePath() + ".urls.txt");
		FilesManagement.writeStringArrayInAFile(outputFile, links, '\n', false);
		Logger.getAnonymousLogger().info(
				"Saved file in: " + outputFile.getAbsolutePath());
		return outputFile;

	}
	
}
