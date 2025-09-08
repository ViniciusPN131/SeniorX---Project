package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportValidationInputStringSerializer {
    
	public static final ExportValidationInputStringSerializer INSTANCE = new ExportValidationInputStringSerializer();
    
    public void serialize(ExportValidationInput exportValidationInput, StringBuilder sb, List<Object> appended) {
		sb.append(exportValidationInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportValidationInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportValidationInput);
		serializeConfig(exportValidationInput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeConfig(ExportValidationInput exportValidationInput, StringBuilder sb, List<Object> appended) {
		sb.append("config=<");
		if (exportValidationInput.config == null) {
			sb.append("null");
		} else {
			exportValidationInput.config.toString(sb, appended);
		}
		sb.append('>');
	}
}
