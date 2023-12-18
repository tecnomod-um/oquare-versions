package um.library.r.connector;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import org.apache.commons.io.IOUtils;
import org.rosuda.REngine.REXP;
import org.rosuda.REngine.REXPMismatchException;
import org.rosuda.REngine.REngineException;
import org.rosuda.REngine.Rserve.RConnection;
import org.rosuda.REngine.Rserve.RFileInputStream;
import org.rosuda.REngine.Rserve.RserveException;

public class RemoteRConnector {
	private static RemoteRConnector instance = null;
	private static String ip;
	private static int port;
	
	private static RConnection rcon = null;
	
	
	protected RemoteRConnector(String ip, int port) {
		this.ip = ip;
		this.port = port;
	}

	public void start() {
		rcon = null;
		try {
			rcon = new RConnection(ip, port);
		} catch (RserveException e) {
			e.printStackTrace();
		}
        if(rcon.isConnected()) {
        	System.out.println("RemoteRConnector - Connected to " + ip + " at " + port );
        	if (rcon.needLogin()) {
        		System.out.println("RemoteRConnector - This connection needs a login");
        	}
        }
	}
	
	public boolean isConnected() {
		if (rcon != null) {
			return rcon.isConnected();
		}
		return false;
	}
	
	/*
	 * Caution, input file must fullfil these requirements:
	 * 	· No comments (#)
	 * 	· One line per instruction
	 * 	· No semicolon ";" at the end of line of each instruction
	 * What does this function?
	 * 	· Removes empty lines from the input file
	 * 	· At the end of each line, it adds a semicolon ";"
	 * Returns a String holding the file "fileName" information
	 */
	public String rFileToString(String fileName) {
		String content = null;
		try {
			content = new Scanner(new File(fileName)).useDelimiter("\\Z").next();
			// Removing empty lines (\n,\t, , \r\n)
			content = content.replaceAll("(?m)^[ \t]*\r?\n", ""); // https://stackoverflow.com/questions/4123385/remove-all-empty-lines
			// Changing \n or \r\n for ";"
			content = content.replaceAll(System.lineSeparator(), ";");
		} catch (IOException e) {
			e.printStackTrace();
			System.exit(1);
		}
		return content;
	}
	
	public void voidEval(String query) {
		if (rcon == null) {
			throw new RuntimeException("No connection defined yet, call start() first");
		}
		try {
			rcon.voidEval(query);
		} catch (RserveException e) {
			e.printStackTrace();
			System.exit(1);
		}
	}
	
	public RFileInputStream openFile(String remotePath) {
		try {
			return rcon.openFile(remotePath);
		} catch (IOException e) {
			e.printStackTrace();
			System.exit(1);
		}
		return null;
	}
	
	/*
	 * Remote file getter, wrapper for openFile, inputStreamToByteArray and removeFile
	 */
	public byte[] getRemoteFile(String remotePath) {
		RFileInputStream rFileInputStream = openFile(remotePath);
		byte[] fileByteArray = rFileInputStreamToByteArray(rFileInputStream);
		removeFile(remotePath);
		rFileInputStream = null;
		return fileByteArray;
	}
	
	public byte[] rFileInputStreamToByteArray(RFileInputStream rFileInputStream) {
		byte[] byteArray = null;
		try {
			byteArray = IOUtils.toByteArray(rFileInputStream);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return byteArray;
	}
	
	public void removeFile(String remotePath) {
		try {
			rcon.removeFile(remotePath);
		} catch (RserveException e) {
			e.printStackTrace();
		}
	}
	
	public REXP parseAndEval(String query) throws RuntimeException {
		if (rcon == null) {
			throw new RuntimeException("No connection defined yet, call start() first");
		}
		REXP result = null;
		try {
			result = rcon.parseAndEval(query);
		} catch (REngineException | REXPMismatchException e) {
			e.printStackTrace();
			System.exit(1);
		}
		return result;
	}
	
	public REXP eval(String query) throws RuntimeException {
		if (rcon == null) {
			throw new RuntimeException("No connection defined yet, call start() first");
		}
		REXP result = null;
		try {
			result = rcon.eval(query);
		} catch (RserveException e) {
			e.printStackTrace();
			System.exit(1);
		}
		return result;
	}
	
	public static synchronized RemoteRConnector getInstance(String ip, int port) {
		if (instance == null)
			instance = new RemoteRConnector(ip, port);
		return instance;
	}
	
	public void end() {
		if (rcon != null && rcon.close()) {
			System.out.println("RemoteRConnector - Connection closed");
			rcon = null;
		} else {
			System.err.println("RemoteRConnector - Could not close connection");
		}
	}

	public static void destroy() {
		if (rcon != null) {
			rcon.close();
		}
		if (instance != null) {
			instance = null;
		}
	}

}
