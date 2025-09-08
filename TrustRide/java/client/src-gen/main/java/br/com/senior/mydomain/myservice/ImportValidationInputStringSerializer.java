package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportValidationInputStringSerializer {
    
	public static final ImportValidationInputStringSerializer INSTANCE = new ImportValidationInputStringSerializer();
    
    public void serialize(ImportValidationInput importValidationInput, StringBuilder sb, List<Object> appended) {
		sb.append(importValidationInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(importValidationInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importValidationInput);
		serializeConfig(importValidationInput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeConfig(ImportValidationInput importValidationInput, StringBuilder sb, List<Object> appended) {
		sb.append("config=<");
		if (importValidationInput.config == null) {
			sb.append("null");
		} else {
			importValidationInput.config.toString(sb, appended);
		}
		sb.append('>');
	}
}
