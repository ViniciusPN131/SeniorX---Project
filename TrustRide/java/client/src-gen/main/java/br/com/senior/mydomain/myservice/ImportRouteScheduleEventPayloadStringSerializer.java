package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportRouteScheduleEventPayloadStringSerializer {
    
	public static final ImportRouteScheduleEventPayloadStringSerializer INSTANCE = new ImportRouteScheduleEventPayloadStringSerializer();
    
    public void serialize(ImportRouteScheduleEventPayload importRouteScheduleEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(importRouteScheduleEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(importRouteScheduleEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importRouteScheduleEventPayload);
		serializeEventpl(importRouteScheduleEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ImportRouteScheduleEventPayload importRouteScheduleEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (importRouteScheduleEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			importRouteScheduleEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
