package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportAddressEventPayloadStringSerializer {
    
	public static final ExportAddressEventPayloadStringSerializer INSTANCE = new ExportAddressEventPayloadStringSerializer();
    
    public void serialize(ExportAddressEventPayload exportAddressEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(exportAddressEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportAddressEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportAddressEventPayload);
		serializeEventpl(exportAddressEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ExportAddressEventPayload exportAddressEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (exportAddressEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			exportAddressEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
