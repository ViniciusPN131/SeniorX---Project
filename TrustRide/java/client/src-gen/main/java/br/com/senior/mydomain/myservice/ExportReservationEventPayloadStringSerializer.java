package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportReservationEventPayloadStringSerializer {
    
	public static final ExportReservationEventPayloadStringSerializer INSTANCE = new ExportReservationEventPayloadStringSerializer();
    
    public void serialize(ExportReservationEventPayload exportReservationEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(exportReservationEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportReservationEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportReservationEventPayload);
		serializeEventpl(exportReservationEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ExportReservationEventPayload exportReservationEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (exportReservationEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			exportReservationEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
