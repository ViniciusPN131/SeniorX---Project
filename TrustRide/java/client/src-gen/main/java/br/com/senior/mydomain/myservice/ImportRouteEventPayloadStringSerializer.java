package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportRouteEventPayloadStringSerializer {
    
	public static final ImportRouteEventPayloadStringSerializer INSTANCE = new ImportRouteEventPayloadStringSerializer();
    
    public void serialize(ImportRouteEventPayload importRouteEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(importRouteEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(importRouteEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importRouteEventPayload);
		serializeEventpl(importRouteEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ImportRouteEventPayload importRouteEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (importRouteEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			importRouteEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
