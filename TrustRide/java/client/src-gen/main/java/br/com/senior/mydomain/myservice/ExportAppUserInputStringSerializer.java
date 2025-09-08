package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportAppUserInputStringSerializer {
    
	public static final ExportAppUserInputStringSerializer INSTANCE = new ExportAppUserInputStringSerializer();
    
    public void serialize(ExportAppUserInput exportAppUserInput, StringBuilder sb, List<Object> appended) {
		sb.append(exportAppUserInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportAppUserInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportAppUserInput);
		serializeConfig(exportAppUserInput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeConfig(ExportAppUserInput exportAppUserInput, StringBuilder sb, List<Object> appended) {
		sb.append("config=<");
		if (exportAppUserInput.config == null) {
			sb.append("null");
		} else {
			exportAppUserInput.config.toString(sb, appended);
		}
		sb.append('>');
	}
}
