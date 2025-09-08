package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportRouteScheduleEventPayloadStringSerializer {
    
	public static final ExportRouteScheduleEventPayloadStringSerializer INSTANCE = new ExportRouteScheduleEventPayloadStringSerializer();
    
    public void serialize(ExportRouteScheduleEventPayload exportRouteScheduleEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(exportRouteScheduleEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportRouteScheduleEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportRouteScheduleEventPayload);
		serializeEventpl(exportRouteScheduleEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ExportRouteScheduleEventPayload exportRouteScheduleEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (exportRouteScheduleEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			exportRouteScheduleEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
