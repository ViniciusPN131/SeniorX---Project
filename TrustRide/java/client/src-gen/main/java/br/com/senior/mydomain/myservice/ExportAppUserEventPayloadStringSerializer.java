package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportAppUserEventPayloadStringSerializer {
    
	public static final ExportAppUserEventPayloadStringSerializer INSTANCE = new ExportAppUserEventPayloadStringSerializer();
    
    public void serialize(ExportAppUserEventPayload exportAppUserEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(exportAppUserEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportAppUserEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportAppUserEventPayload);
		serializeEventpl(exportAppUserEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ExportAppUserEventPayload exportAppUserEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (exportAppUserEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			exportAppUserEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
