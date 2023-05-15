package um.library.log;

public class DefaultFileLogger extends LoggerInitialization {

	protected String getPropertiesFileContent() {

		String result = "";

		result += "##############################################################################\n";
		result += "## SOURCE: http://tutorials.jenkov.com/java-logging/configuration.html\n";
		result += "##############################################################################\n";
		result += "\n";
		result += "## Set the default logging level for the root logger\n";
		result += ".level=INFO\n";
		result += "\n";
		result += "## The following creates two handlers\n";
		result += "handlers=java.util.logging.FileHandler\n";
		result += "\n";
		result += "## Specify the location and name of the log file\n";
		result += "## We specify it dinamically in the java code.\n";
		result += "java.util.logging.FileHandler.pattern=log/log.%u.%g.log\n";
		result += "java.util.logging.FileHandler.level=ALL\n";
		result += "java.util.logging.FileHandler.append=true\n";
		result += "java.util.logging.FileHandler.formatter=java.util.logging.SimpleFormatter\n";
		result += "java.util.logging.FileHandler.count=30\n";

		return result;

	}
	
}
