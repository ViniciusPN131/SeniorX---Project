package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportAddressOutputStringSerializer {
    
	public static final ImportAddressOutputStringSerializer INSTANCE = new ImportAddressOutputStringSerializer();
    
    public void serialize(ImportAddressOutput importAddressOutput, StringBuilder sb, List<Object> appended) {
		sb.append(importAddressOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(importAddressOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importAddressOutput);
		serializeImportJobId(importAddressOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeImportJobId(ImportAddressOutput importAddressOutput, StringBuilder sb) {
		sb.append("importJobId=").append(importAddressOutput.importJobId == null ? "null" : importAddressOutput.importJobId);
	}
}
