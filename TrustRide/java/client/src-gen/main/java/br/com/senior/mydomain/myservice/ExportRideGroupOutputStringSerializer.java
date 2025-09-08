package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportRideGroupOutputStringSerializer {
    
	public static final ExportRideGroupOutputStringSerializer INSTANCE = new ExportRideGroupOutputStringSerializer();
    
    public void serialize(ExportRideGroupOutput exportRideGroupOutput, StringBuilder sb, List<Object> appended) {
		sb.append(exportRideGroupOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportRideGroupOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportRideGroupOutput);
		serializeExportJobId(exportRideGroupOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeExportJobId(ExportRideGroupOutput exportRideGroupOutput, StringBuilder sb) {
		sb.append("exportJobId=").append(exportRideGroupOutput.exportJobId == null ? "null" : exportRideGroupOutput.exportJobId);
	}
}
