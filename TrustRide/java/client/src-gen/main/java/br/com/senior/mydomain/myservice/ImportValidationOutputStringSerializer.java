package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportValidationOutputStringSerializer {
    
	public static final ImportValidationOutputStringSerializer INSTANCE = new ImportValidationOutputStringSerializer();
    
    public void serialize(ImportValidationOutput importValidationOutput, StringBuilder sb, List<Object> appended) {
		sb.append(importValidationOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(importValidationOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importValidationOutput);
		serializeImportJobId(importValidationOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeImportJobId(ImportValidationOutput importValidationOutput, StringBuilder sb) {
		sb.append("importJobId=").append(importValidationOutput.importJobId == null ? "null" : importValidationOutput.importJobId);
	}
}
