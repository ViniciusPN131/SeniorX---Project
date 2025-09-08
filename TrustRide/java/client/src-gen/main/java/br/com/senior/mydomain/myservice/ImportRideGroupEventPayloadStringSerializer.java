package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportRideGroupEventPayloadStringSerializer {
    
	public static final ImportRideGroupEventPayloadStringSerializer INSTANCE = new ImportRideGroupEventPayloadStringSerializer();
    
    public void serialize(ImportRideGroupEventPayload importRideGroupEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(importRideGroupEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(importRideGroupEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importRideGroupEventPayload);
		serializeEventpl(importRideGroupEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ImportRideGroupEventPayload importRideGroupEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (importRideGroupEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			importRideGroupEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
