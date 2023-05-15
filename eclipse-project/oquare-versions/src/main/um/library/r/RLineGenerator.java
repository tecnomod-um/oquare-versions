package um.library.r;

import java.util.List;

class DecimalRLineGenerator extends RLineGenerator {

	public DecimalRLineGenerator(int totalElements) {
		super(totalElements);
	}

	@Override
	protected <T> String formatValue(T obj) {
		return obj.toString();
	}
	
}

class StringRLineGenerator extends RLineGenerator {

	public StringRLineGenerator(int totalElements) {
		super(totalElements);
	}

	@Override
	protected <T> String formatValue(T obj) {
		return "\"" + obj.toString() + "\"";
	}
	
}

public abstract class RLineGenerator {
	private int totalElements = 0;
	
	
	public RLineGenerator(int totalElements) {
		this.totalElements = totalElements;
	}

	protected abstract <T> String formatValue(T obj);
	
	public String dataFrameRLine(String dataframe, List<String> keys) {
		StringBuilder rLine = new StringBuilder();
		rLine.append(dataframe + " <- data.frame(");
		int total = keys.size();
		int count = 0;
		for (String str : keys) {
			if (str.contains("scaled_")) { //Removing "scaled_" in the map vars. for proper .R script output
				str = str.replace("scaled_", "");
			}
			rLine.append(str);
			if (count+1 != total) {
				rLine.append(",");
			}
			count++;
		}
		rLine.append(")");
		rLine.append(System.lineSeparator());
		return rLine.toString();
	}
	
	public <T> String metricRLine(String key, List<T> values) {
		StringBuilder rLine = new StringBuilder(); // Using default 16 character size
		rLine.append(key + " <- c(");
		int count = 0;
		for (T value : values) {
			rLine.append(formatValue(value));
			if (count+1 != totalElements) {
				rLine.append(",");
			}
			count++;
		}
		rLine.append(")");
		rLine.append(System.lineSeparator());
		return rLine.toString();
	}
}
