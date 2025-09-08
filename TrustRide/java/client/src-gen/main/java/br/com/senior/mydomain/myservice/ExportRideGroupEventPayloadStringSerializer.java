package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportRideGroupEventPayloadStringSerializer {
    
	public static final ExportRideGroupEventPayloadStringSerializer INSTANCE = new ExportRideGroupEventPayloadStringSerializer();
    
    public void serialize(ExportRideGroupEventPayload exportRideGroupEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(exportRideGroupEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportRideGroupEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportRideGroupEventPayload);
		serializeEventpl(exportRideGroupEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ExportRideGroupEventPayload exportRideGroupEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (exportRideGroupEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			exportRideGroupEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
