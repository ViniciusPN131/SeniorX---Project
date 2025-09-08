package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportAddressOutputStringSerializer {
    
	public static final ExportAddressOutputStringSerializer INSTANCE = new ExportAddressOutputStringSerializer();
    
    public void serialize(ExportAddressOutput exportAddressOutput, StringBuilder sb, List<Object> appended) {
		sb.append(exportAddressOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportAddressOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportAddressOutput);
		serializeExportJobId(exportAddressOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeExportJobId(ExportAddressOutput exportAddressOutput, StringBuilder sb) {
		sb.append("exportJobId=").append(exportAddressOutput.exportJobId == null ? "null" : exportAddressOutput.exportJobId);
	}
}
