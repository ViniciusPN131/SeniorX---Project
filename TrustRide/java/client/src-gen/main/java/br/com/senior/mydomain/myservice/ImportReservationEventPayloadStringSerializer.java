package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportReservationEventPayloadStringSerializer {
    
	public static final ImportReservationEventPayloadStringSerializer INSTANCE = new ImportReservationEventPayloadStringSerializer();
    
    public void serialize(ImportReservationEventPayload importReservationEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(importReservationEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(importReservationEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importReservationEventPayload);
		serializeEventpl(importReservationEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ImportReservationEventPayload importReservationEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (importReservationEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			importReservationEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
