package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportValidationEventPayloadStringSerializer {
    
	public static final ImportValidationEventPayloadStringSerializer INSTANCE = new ImportValidationEventPayloadStringSerializer();
    
    public void serialize(ImportValidationEventPayload importValidationEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(importValidationEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(importValidationEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importValidationEventPayload);
		serializeEventpl(importValidationEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ImportValidationEventPayload importValidationEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (importValidationEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			importValidationEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
