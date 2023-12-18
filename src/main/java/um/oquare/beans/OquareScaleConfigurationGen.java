package um.oquare.beans;

import java.util.HashMap;

import um.gwt.shared.oquare.astrid.Scale;
import um.gwt.shared.oquare.model.OquareScaleConfiguration;

public class OquareScaleConfigurationGen {
		
	public static OquareScaleConfiguration createObject (oquare.modification.OquareScaleConfiguration scaleConfiguration) {
		OquareScaleConfiguration obj = new OquareScaleConfiguration();
		obj.setScaleMapByMetrics(new HashMap<String, Scale>());
		for ( String key : scaleConfiguration.getScaleMap().keySet() ) {
			obj.getScaleMapByMetrics().put(key, scaleConfiguration.getScale(key));
 		}
		return obj;
	}
	
}
