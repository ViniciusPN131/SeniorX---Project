package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportAddressInputStringSerializer {
    
	public static final ImportAddressInputStringSerializer INSTANCE = new ImportAddressInputStringSerializer();
    
    public void serialize(ImportAddressInput importAddressInput, StringBuilder sb, List<Object> appended) {
		sb.append(importAddressInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(importAddressInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importAddressInput);
		serializeConfig(importAddressInput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeConfig(ImportAddressInput importAddressInput, StringBuilder sb, List<Object> appended) {
		sb.append("config=<");
		if (importAddressInput.config == null) {
			sb.append("null");
		} else {
			importAddressInput.config.toString(sb, appended);
		}
		sb.append('>');
	}
}
