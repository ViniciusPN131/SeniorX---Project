package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportRideGroupInputStringSerializer {
    
	public static final ExportRideGroupInputStringSerializer INSTANCE = new ExportRideGroupInputStringSerializer();
    
    public void serialize(ExportRideGroupInput exportRideGroupInput, StringBuilder sb, List<Object> appended) {
		sb.append(exportRideGroupInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportRideGroupInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportRideGroupInput);
		serializeConfig(exportRideGroupInput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeConfig(ExportRideGroupInput exportRideGroupInput, StringBuilder sb, List<Object> appended) {
		sb.append("config=<");
		if (exportRideGroupInput.config == null) {
			sb.append("null");
		} else {
			exportRideGroupInput.config.toString(sb, appended);
		}
		sb.append('>');
	}
}
