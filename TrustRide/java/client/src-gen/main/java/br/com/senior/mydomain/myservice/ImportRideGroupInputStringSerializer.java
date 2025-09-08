package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportRideGroupInputStringSerializer {
    
	public static final ImportRideGroupInputStringSerializer INSTANCE = new ImportRideGroupInputStringSerializer();
    
    public void serialize(ImportRideGroupInput importRideGroupInput, StringBuilder sb, List<Object> appended) {
		sb.append(importRideGroupInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(importRideGroupInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importRideGroupInput);
		serializeConfig(importRideGroupInput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeConfig(ImportRideGroupInput importRideGroupInput, StringBuilder sb, List<Object> appended) {
		sb.append("config=<");
		if (importRideGroupInput.config == null) {
			sb.append("null");
		} else {
			importRideGroupInput.config.toString(sb, appended);
		}
		sb.append('>');
	}
}
