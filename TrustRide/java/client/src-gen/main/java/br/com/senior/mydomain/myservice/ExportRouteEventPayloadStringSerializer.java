package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportRouteEventPayloadStringSerializer {
    
	public static final ExportRouteEventPayloadStringSerializer INSTANCE = new ExportRouteEventPayloadStringSerializer();
    
    public void serialize(ExportRouteEventPayload exportRouteEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(exportRouteEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportRouteEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportRouteEventPayload);
		serializeEventpl(exportRouteEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ExportRouteEventPayload exportRouteEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (exportRouteEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			exportRouteEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
