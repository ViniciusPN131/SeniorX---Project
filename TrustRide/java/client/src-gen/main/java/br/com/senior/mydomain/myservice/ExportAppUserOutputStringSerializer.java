package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportAppUserOutputStringSerializer {
    
	public static final ExportAppUserOutputStringSerializer INSTANCE = new ExportAppUserOutputStringSerializer();
    
    public void serialize(ExportAppUserOutput exportAppUserOutput, StringBuilder sb, List<Object> appended) {
		sb.append(exportAppUserOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportAppUserOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportAppUserOutput);
		serializeExportJobId(exportAppUserOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeExportJobId(ExportAppUserOutput exportAppUserOutput, StringBuilder sb) {
		sb.append("exportJobId=").append(exportAppUserOutput.exportJobId == null ? "null" : exportAppUserOutput.exportJobId);
	}
}
