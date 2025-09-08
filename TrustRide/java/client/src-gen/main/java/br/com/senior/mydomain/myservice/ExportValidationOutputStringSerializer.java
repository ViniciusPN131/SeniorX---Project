package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportValidationOutputStringSerializer {
    
	public static final ExportValidationOutputStringSerializer INSTANCE = new ExportValidationOutputStringSerializer();
    
    public void serialize(ExportValidationOutput exportValidationOutput, StringBuilder sb, List<Object> appended) {
		sb.append(exportValidationOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportValidationOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportValidationOutput);
		serializeExportJobId(exportValidationOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeExportJobId(ExportValidationOutput exportValidationOutput, StringBuilder sb) {
		sb.append("exportJobId=").append(exportValidationOutput.exportJobId == null ? "null" : exportValidationOutput.exportJobId);
	}
}
