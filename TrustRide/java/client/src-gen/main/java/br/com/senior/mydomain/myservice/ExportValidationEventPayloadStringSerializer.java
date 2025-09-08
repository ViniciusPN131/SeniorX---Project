package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportValidationEventPayloadStringSerializer {
    
	public static final ExportValidationEventPayloadStringSerializer INSTANCE = new ExportValidationEventPayloadStringSerializer();
    
    public void serialize(ExportValidationEventPayload exportValidationEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(exportValidationEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportValidationEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportValidationEventPayload);
		serializeEventpl(exportValidationEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ExportValidationEventPayload exportValidationEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (exportValidationEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			exportValidationEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
