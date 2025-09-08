package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportAppUserInputStringSerializer {
    
	public static final ImportAppUserInputStringSerializer INSTANCE = new ImportAppUserInputStringSerializer();
    
    public void serialize(ImportAppUserInput importAppUserInput, StringBuilder sb, List<Object> appended) {
		sb.append(importAppUserInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(importAppUserInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importAppUserInput);
		serializeConfig(importAppUserInput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeConfig(ImportAppUserInput importAppUserInput, StringBuilder sb, List<Object> appended) {
		sb.append("config=<");
		if (importAppUserInput.config == null) {
			sb.append("null");
		} else {
			importAppUserInput.config.toString(sb, appended);
		}
		sb.append('>');
	}
}
