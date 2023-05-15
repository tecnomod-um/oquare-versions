package um.library.log;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Scanner;

public class MultipleLogger extends LoggerInitialization {

	private final LinkedList<LoggerInitialization> loggers;

	public MultipleLogger(LoggerInitialization... loggers) {
		this.loggers = new LinkedList<LoggerInitialization>();
		for (LoggerInitialization li : loggers) {
			this.loggers.add(li);
		}
	}

	@Override
	protected String getPropertiesFileContent() {

		String[] propertiesFileContent = new String[loggers.size()];
		for ( int i = 0; i < loggers.size(); i++ ) {
			String loggerPropertyFile = loggers.get(i).getPropertiesFileContent();
			propertiesFileContent[i] = loggerPropertyFile;
		}

		return unifyPropertiesFiles(propertiesFileContent);
		
	}

	private String unifyPropertiesFiles(String... propertiesFiles) {

		// STEP 1: initialize the result and the aggregated fields
		String result = "";
		HashSet<String> defaultLevels = new HashSet<String>();
		HashSet<String> handlers = new HashSet<String>();

		// STEP 2: cover all the lines from the properties files
		for (String currentPropertiesFile : propertiesFiles) {

			Scanner scanner = new Scanner(currentPropertiesFile);
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();

				// STEP 2.1: unify the field handlers
				if (line.startsWith("handlers")) {
					handlers.add(line.split("=")[1]);
				}
				// STEP 2.2: unify the default level of the logs
				else if (line.startsWith(".level")) {
					defaultLevels.add(line.split("=")[1]);
				} else {
					result += line + System.getProperty("line.separator");
				}

			}
			scanner.close();
		}

		// STEP 3: add the handlers unified
		String unifiedHandlers = "";
		for (String currentHandler : handlers) {
			unifiedHandlers += currentHandler + ",";
		}
		if (unifiedHandlers.endsWith(","))
			unifiedHandlers.substring(0, unifiedHandlers.length() - 2);
		unifiedHandlers = "handlers=" + unifiedHandlers;
		result = unifiedHandlers + System.getProperty("line.separator")
				+ result;

		// STEP 4: add the default levels unified
		String consesueDefaultLevel = null;
		for (String defaultLevel : defaultLevels) {
			if (consesueDefaultLevel == null) {
				consesueDefaultLevel = defaultLevel;
			} else {
				if (consesueDefaultLevel.compareTo(defaultLevel) != 0) {
					consesueDefaultLevel = null;
					break;
				}
			}
		}
		if (consesueDefaultLevel == null) {
			result = ".level=ALL\n" + result;
		} else {
			result = ".level=" + consesueDefaultLevel + "\n" + result;
		}

		return result;

	}
}
