package um.oquare.versions.tools;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.xml.bind.JAXBException;

import org.apache.commons.io.FileUtils;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.commons.io.FileUtils;

import com.sun.jersey.api.client.Client;
import com.sun.jersey.api.client.ClientResponse;
import com.sun.jersey.api.client.WebResource;

import um.gwt.shared.oquare.model.Oquare;
import um.library.xml.LoadFromXML;

public class IOManager {
	
	private static final Integer CONNECT_TIMEOUT = null; // 86400000;
	private static final Integer READ_TIMEOUT = null; // 86400000;
	
//	public static void writeData(String outputPath, String fileExt, byte[] data) {
//		writeData(outputPath + "." + fileExt, data);
//	}
	
	public static void writeData(String directory, String file, byte[] data) {
		if (!directory.endsWith(File.separator)) {
			directory += File.separator;
		}
		
		OutputStream out = null;
		try {
			out = new FileOutputStream(directory+file);
			out.write(data);
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static boolean existsDir(String directory) {
		Path path = Paths.get(directory);
		return Files.exists(path);
	}
	
	private static String setSeparator(String directory) {
		if (!directory.endsWith(File.separator)) {
			return directory += File.separator;
		}
		return directory;
	}
	
	public static boolean existsDir(String directory, String subdirectory) {
		directory = setSeparator(directory);
		String pathStr = concatDirSubDir(directory, subdirectory);
		Path path = Paths.get(pathStr);
		return Files.exists(path);
	}
	
	// Returns directory/subdirectory/ (checks if directory doesnt have a File.separator)
	public static String concatDirSubDir(String directory, String subdirectory) {
		directory = setSeparator(directory);
		subdirectory = setSeparator(subdirectory);
		return directory + subdirectory;
	}
	
	public static String concatDirFile(String directory, String file) {
		directory = setSeparator(directory);
		return directory + file;
	}
	
	public static String createDir(String directory) {
		Path path = Paths.get(directory);
		if (Files.exists(path)) {
			throw new RuntimeException("Failed: Could not create directory '" + directory + "' it already exists"); 
		}
		try {
			Files.createDirectories(Paths.get(directory));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return path.toAbsolutePath().toString() + File.separator;
	}
	
	public static void deleteDir(String directory) {
		try {
			FileUtils.deleteDirectory(new File(directory));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static String createDir(String directory, String name) {
		directory = setSeparator(directory);
		String pathStr = concatDirSubDir(directory, name);
		Path path = Paths.get(pathStr);
		if (Files.exists(path)) {
			throw new RuntimeException("Failed: Could not create directory '" + pathStr + "' it already exists"); 
		}
		try {
			Files.createDirectories(Paths.get(directory + name));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return path.toAbsolutePath().toString() + File.separator;
	}
	
	public static File download(String filePrefix, URL url) throws IOException {
		// Create the file to return
		File tmpOntologyFile = File.createTempFile(filePrefix, "");
		// Try as WS
		try {
			System.out.println("Trying as WS...");
			System.out.println(url.toURI().toURL().toString());
			Client client = Client.create();
			if (CONNECT_TIMEOUT != null) {
				client.setConnectTimeout(CONNECT_TIMEOUT);
			}
			if (READ_TIMEOUT != null) {
				client.setReadTimeout(READ_TIMEOUT);
			}
			WebResource webResource = client.resource(url.toURI().toURL().toString());
			ClientResponse response = webResource.accept("application/json").get(ClientResponse.class);
			if (response.getStatus() != 200) {
				throw new RuntimeException("Failed : HTTP error code : " + response.getStatus());
			}
			FileUtils.writeStringToFile(tmpOntologyFile, response.getEntity(String.class));
			return tmpOntologyFile;
		} catch (Exception ex) {
			ex.printStackTrace();
			System.out.println(ex.getMessage());
		}
		// Try as common URL
		try {
			System.out.println("Trying as URL...");
			System.out.println(url.toURI().toURL().toString());
			while (getRedirectedURL(url) != null) {
				url = getRedirectedURL(url);
				System.out.println(url.toURI().toURL().toString());
			}
			// Download the file
			ReadableByteChannel rbc = Channels.newChannel(url.openStream());
			FileOutputStream fos = new FileOutputStream(tmpOntologyFile.getPath());
			fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);
			fos.close();
			rbc.close();
			return tmpOntologyFile;
		} catch (Exception ex) {
			ex.printStackTrace();
			System.out.println(ex.getMessage());
		}
		return null;
	}
	
	public static String readFile(String path) {
		String content = null;
		try {
			byte[] encoded = Files.readAllBytes(Paths.get(path));
			content = new String(encoded, "UTF-8");
		} catch (IOException e) {
			e.printStackTrace();
		}
		return content;
	}
	
	public static Collection<Oquare> getOquareFromPath(String path) {
		File pathFile = new File(path.replace("\\", "/"));
		ArrayList<Oquare> listOquare = new ArrayList<>();
		if (pathFile != null && pathFile.isDirectory()) {
			listOquare.addAll(getOquareFromPathRecursive(pathFile));
		} else {
			throw new RuntimeException("RGenerator - Failed: '" + pathFile.getAbsoluteFile() + "' is not a directory!");
		}
		return listOquare;
	}
	
	private static Collection<Oquare> getOquareFromPathRecursive(File file) {
		ArrayList<Oquare> oquareList = new ArrayList<>();
		if (file.isDirectory()) {
			// do you have permission to read this directory?
			if (file.canRead()) {
				for (File temp : file.listFiles()) {
					if (temp.isDirectory()) {
						Collection<Oquare> list = getOquareFromPathRecursive(temp);
						if (!list.isEmpty()) {
							oquareList.addAll(getOquareFromPathRecursive(temp));
						}
					} else {
						if (temp.getName().matches("^oquareResult_.*$")) {
							Oquare oquareResult = null;
							try {
								oquareResult = (Oquare) LoadFromXML.file2obj(Oquare.class, temp.getAbsoluteFile());
							} catch (JAXBException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
							oquareList.add(oquareResult);
						}
					}
				}
			} else {
				throw new RuntimeException("RGenerator - Failed: '" + file.getAbsoluteFile() + "' Permission Denied");
			}
		}
		return oquareList;
	}
	
	private static URL getRedirectedURL(URL url) throws URISyntaxException, ClientProtocolException, IOException {
		CloseableHttpClient httpClient = HttpClients.createDefault();
		HttpClientContext context = HttpClientContext.create();
		HttpGet httpGet = new HttpGet(url.toURI().toURL().toString());
		CloseableHttpResponse response = httpClient.execute(httpGet, context);
		response.getStatusLine().getStatusCode();
		// Get all redirection locations
		List<URI> redirectLocations = context.getRedirectLocations();
		if (redirectLocations == null) {
			httpClient.close();
			return null;
		}
		if (redirectLocations.size() == 1) {
			url = redirectLocations.get(0).toURL();
			httpClient.close();
			return url;
		}
		if (redirectLocations.size() > 1) {
			throw new IllegalStateException(
					"The ontology could not been downloaded because there were more than one redirection.");
		}
		return null;
	}
	
}
