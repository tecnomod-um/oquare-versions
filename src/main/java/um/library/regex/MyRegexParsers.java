package um.library.regex;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class MyRegexParsers {

	public static String extractInputParameter(String idParam,
			String inputString) {

		if ( ! inputString.contains(idParam) ) return null;
		
		// Nos quedamos con el string a partir del par‡metro que se busca...
		inputString = inputString.substring(inputString.indexOf("--"+idParam), inputString.length());
		//java.util.regex.Pattern p1 = java.util.regex.Pattern.compile("--"+ idParam + " \"");
		
		if (inputString.matches("--"+idParam+" \"([^\"]+)(\")(.*)")) {
			// Regular expression: --{idParam} ([^ \t\r\n\v\f]*), where [^
			// \t\r\n\v\f]=Non-whitespace characters
			java.util.regex.Pattern p1 = java.util.regex.Pattern.compile("--"+idParam+" \"([^\"]+)(\")(.*)",
					java.util.regex.Pattern.CASE_INSENSITIVE
							| java.util.regex.Pattern.DOTALL);
			java.util.regex.Matcher m1 = p1.matcher(inputString);
			if (m1.find()) {
				return m1.group(1);
			}
		} else {
			// Regular expression: --{idParam} ([^ \t\r\n\v\f]*), where [^
			// \t\r\n\v\f]=Non-whitespace characters
			java.util.regex.Pattern p1 = java.util.regex.Pattern.compile("--"
					+ idParam + " ([^ \\t\\r\\n\\v\\f]*)",
					java.util.regex.Pattern.CASE_INSENSITIVE
							| java.util.regex.Pattern.DOTALL);
			java.util.regex.Matcher m1 = p1.matcher(inputString);
			if (m1.find()) {
				return m1.group(1);
			}
		}

		return null;

	}

	/**
	 * Parse an input string with pairs Id1=Value1,...,IdX=ValueX and return as
	 * a HashMap. The input string contains pairs of Id=Value, where id is
	 * expressed as an identifier of letters and numbers, and Value is a double
	 * value.
	 * 
	 * @param inputString
	 *            String to be parsed
	 * 
	 * @return Map with the information of the string
	 * 
	 */
	public static HashMap<String, Double> extractAssignParam_StringDouble(
			String inputString) {

		// Create the result variable
		HashMap<String, Double> result = new HashMap<String, Double>();

		// Split the input string using , as the separator
		String[] valuesInputString = inputString.split(",");

		// For each pair of values we check that they fit to a regular
		// expression:
		// ([^ \t\r\n\v\f])*=([^ \t\r\n\v\f])*, where [^
		// \t\r\n\v\f]=Non-whitespace characters
		for (String currenPairOfValues : valuesInputString) {
			java.util.regex.Pattern p1 = java.util.regex.Pattern.compile(
					"([a-z0-9]*)=([a-z0-9.]*)",
					java.util.regex.Pattern.CASE_INSENSITIVE
							| java.util.regex.Pattern.DOTALL);
			java.util.regex.Matcher m1 = p1.matcher(currenPairOfValues);
			if (m1.find()) {
				try {
					result.put(m1.group(1), Double.parseDouble(m1.group(2)));
				} catch (NumberFormatException e) {
					throw new IllegalArgumentException(
							"The format of the input array does not fit with the expected one");
				}
			}
		}

		if (result.size() != valuesInputString.length) {
			throw new IllegalArgumentException(
					"The format of the input array does not fit with the expected one");
		}

		return result;

	}

	/**
	 * Parse an input string with a list of Doubles separated by ',' and return
	 * as a LinkedList<Double>.
	 * 
	 * @param inputString
	 *            String to be parsed
	 * 
	 * @return List with the double values parsed
	 */
	public static LinkedList<Double> extractDoubleList(String inputString) {

		// Create the result variable
		LinkedList<Double> result = new LinkedList<Double>();

		// Split the input string using , as the separator and create double
		// values...
		String[] valuesInputString = inputString.split(",");
		for (String currentDoubleStr : valuesInputString) {
			try {
				Double currentDouble = Double.parseDouble(currentDoubleStr);
				result.add(currentDouble);
			} catch (NumberFormatException e) {
				throw new NumberFormatException("The parameter \""
						+ inputString
						+ "\" contain elements that are not doubles.");
			}

		}

		return result;

	}

	/**
	 * Parse an input string with a list of Integers separated by ',' and return
	 * as a LinkedList<Integer>.
	 * 
	 * @param inputString
	 *            String to be parsed
	 * 
	 * @return List with the integer values parsed
	 */
	public static LinkedList<Integer> extractIntegerList(String inputString) {

		// Create the result variable
		LinkedList<Integer> result = new LinkedList<Integer>();

		// Split the input string using , as the separator and create integer
		// values...
		String[] valuesInputString = inputString.split(",");
		for (String currentIntegerStr : valuesInputString) {
			try {
				Integer currentInteger = Integer.parseInt(currentIntegerStr);
				result.add(currentInteger);
			} catch (NumberFormatException e) {
				throw new NumberFormatException("The parameter \""
						+ inputString
						+ "\" contain elements that are not integer.");
			}

		}

		return result;

	}

	public static List<String> extractStringList(String inputString) {

		// Create the result variable
		LinkedList<String> result = new LinkedList<String>();

		// Split the input string using , as the separator and create integer
		// values...
		return Arrays.asList(inputString.split(","));

	}

	// REGEX FOR PROCESSING THE STRING THAT CODIFIES THE COVERAGE THRESHOLD...

	/**
	 * Regex to recognize the string [2 (16.67%), 12 (100%)]. It will generate
	 * four groups (2, 16.67, 12, 100).
	 * 
	 * @return String with the regex codified
	 */
	private static String getRegex_Coverage() {
		// Regular expression: (\\d+)[ ]\\((\\d+[\\.\\d+]*)[%]\\), recognise [2
		// (16.67%), 12 (100%)], where 2/12 is integer and 16.67/100 double...
		return "\\[(\\d+)[ ]\\((\\d+[\\.\\d+]*)[%]\\)[,][ ](\\d+)[ ]\\((\\d+[\\.\\d+]*)[%]\\)\\]";
	}

	/**
	 * Given the string [2 (16.67%), 12 (100%)] return the minimum coverage
	 * expressed as number of labels. In this example would return 2.
	 * 
	 * @param intervalCoverageTxt
	 *            String that codifies the coverage interval.
	 * @return Minimum number of labels of the coverage interval.
	 */
	public static Integer parseIntervalCoverage_Labels_getMin(
			String intervalCoverageTxt) {

		java.util.regex.Pattern p1 = java.util.regex.Pattern.compile(
				getRegex_Coverage(), java.util.regex.Pattern.CASE_INSENSITIVE
						| java.util.regex.Pattern.DOTALL);
		java.util.regex.Matcher m1 = p1.matcher(intervalCoverageTxt);
		if (m1.find()) {
			return new Integer(m1.group(1).toString());
		}

		return null;

	}

	/**
	 * Given the string [2 (16.67%), 12 (100%)] return the minimum coverage
	 * expressed as PERCENTAGE of labels. In this example would return 16.67.
	 * 
	 * @param intervalCoverageTxt
	 *            String that codifies the coverage interval.
	 * @return Minimum percentage of labels of the coverage interval.
	 */
	public static Double parseIntervalCoverage_Perct_getMin(
			String intervalCoverageTxt) {

		java.util.regex.Pattern p1 = java.util.regex.Pattern.compile(
				getRegex_Coverage(), java.util.regex.Pattern.CASE_INSENSITIVE
						| java.util.regex.Pattern.DOTALL);
		java.util.regex.Matcher m1 = p1.matcher(intervalCoverageTxt);
		if (m1.find()) {
			return new Double(m1.group(2).toString());
		}

		return null;
	}

	/**
	 * Given the string [2 (16.67%), 12 (100%)] return the maximum coverage
	 * expressed as number of labels. In this example would return 12.
	 * 
	 * @param intervalCoverageTxt
	 *            String that codifies the coverage interval.
	 * @return Maximum number of labels of the coverage interval.
	 */
	public static Integer parseIntervalCoverage_Labels_getMax(
			String intervalCoverageTxt) {

		java.util.regex.Pattern p1 = java.util.regex.Pattern.compile(
				getRegex_Coverage(), java.util.regex.Pattern.CASE_INSENSITIVE
						| java.util.regex.Pattern.DOTALL);
		java.util.regex.Matcher m1 = p1.matcher(intervalCoverageTxt);
		if (m1.find()) {
			return new Integer(m1.group(3).toString());
		}

		return null;

	}

	/**
	 * Given the string [2 (16.67%), 12 (100%)] return the minimum coverage
	 * expressed as PERCENTAGE of labels. In this example would return 100.
	 * 
	 * @param intervalCoverageTxt
	 *            String that codifies the coverage interval.
	 * @return Maximum percentage of labels of the coverage interval.
	 */
	public static Double parseIntervalCoverage_Perct_getMax(
			String intervalCoverageTxt) {

		java.util.regex.Pattern p1 = java.util.regex.Pattern.compile(
				getRegex_Coverage(), java.util.regex.Pattern.CASE_INSENSITIVE
						| java.util.regex.Pattern.DOTALL);
		java.util.regex.Matcher m1 = p1.matcher(intervalCoverageTxt);
		if (m1.find()) {
			return new Double(m1.group(4).toString());
		}

		return null;

	}

}
