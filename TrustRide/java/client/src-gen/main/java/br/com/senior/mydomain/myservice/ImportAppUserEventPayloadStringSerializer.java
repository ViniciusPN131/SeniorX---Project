package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportAppUserEventPayloadStringSerializer {
    
	public static final ImportAppUserEventPayloadStringSerializer INSTANCE = new ImportAppUserEventPayloadStringSerializer();
    
    public void serialize(ImportAppUserEventPayload importAppUserEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(importAppUserEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(importAppUserEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importAppUserEventPayload);
		serializeEventpl(importAppUserEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ImportAppUserEventPayload importAppUserEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (importAppUserEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			importAppUserEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
