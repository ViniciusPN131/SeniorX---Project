package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportAddressEventPayloadStringSerializer {
    
	public static final ImportAddressEventPayloadStringSerializer INSTANCE = new ImportAddressEventPayloadStringSerializer();
    
    public void serialize(ImportAddressEventPayload importAddressEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append(importAddressEventPayload.getClass().getSimpleName()).append(" [");
		if (appended.contains(importAddressEventPayload)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importAddressEventPayload);
		serializeEventpl(importAddressEventPayload, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEventpl(ImportAddressEventPayload importAddressEventPayload, StringBuilder sb, List<Object> appended) {
		sb.append("eventpl=<");
		if (importAddressEventPayload.eventpl == null) {
			sb.append("null");
		} else {
			importAddressEventPayload.eventpl.toString(sb, appended);
		}
		sb.append('>');
	}
}
