package br.com.senior.mydomain.myservice;

import java.util.List;

public class ExportAddressInputStringSerializer {
    
	public static final ExportAddressInputStringSerializer INSTANCE = new ExportAddressInputStringSerializer();
    
    public void serialize(ExportAddressInput exportAddressInput, StringBuilder sb, List<Object> appended) {
		sb.append(exportAddressInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(exportAddressInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(exportAddressInput);
		serializeConfig(exportAddressInput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeConfig(ExportAddressInput exportAddressInput, StringBuilder sb, List<Object> appended) {
		sb.append("config=<");
		if (exportAddressInput.config == null) {
			sb.append("null");
		} else {
			exportAddressInput.config.toString(sb, appended);
		}
		sb.append('>');
	}
}
