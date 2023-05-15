package um.library.log;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.LogManager;

public abstract class LoggerInitialization {

	public void loadLoggerConfiguration() {

		try {
			// STEP 1: create the configuration file in a tmp file
			File tmpConfigFile;
			tmpConfigFile = File.createTempFile("logconfig", ".properties");
			PrintWriter pw = new PrintWriter(tmpConfigFile);
			pw.println(getPropertiesFileContent());
			pw.close();

			// STEP 2: load the properties
			FileInputStream fis = new FileInputStream(tmpConfigFile);
			LogManager.getLogManager().readConfiguration(fis);
			
			// STEP 3: remove the tmp file
			tmpConfigFile.delete();
			
		} catch (IOException ex) {
			throw new IllegalStateException();
		}
	}

	protected abstract String getPropertiesFileContent();
	
}
