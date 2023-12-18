package um.library.log;

public class DefaultConsoleLoggger extends LoggerInitialization {

	protected String getPropertiesFileContent() {

		String result = "";

		result += "##############################################################################\n";
		result += "## SOURCE: http://tutorials.jenkov.com/java-logging/configuration.html\n";
		result += "##############################################################################\n";
		result += "\n";
		result += "## Set the default logging level for the root logger\n";
		result += ".level=ALL\n";
		result += "\n";
		result += "## The following creates two handlers\n";
		result += "handlers=java.util.logging.ConsoleHandler\n";
		result += "\n";
		result += "## Set the default logging level\n";
		result += "java.util.logging.ConsoleHandler.level=ALL\n";
		result += "java.util.logging.ConsoleHandler.formatter=java.util.logging.SimpleFormatter\n";

		return result;

	}
	
}
