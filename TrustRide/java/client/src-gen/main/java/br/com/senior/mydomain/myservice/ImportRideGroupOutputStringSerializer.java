package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportRideGroupOutputStringSerializer {
    
	public static final ImportRideGroupOutputStringSerializer INSTANCE = new ImportRideGroupOutputStringSerializer();
    
    public void serialize(ImportRideGroupOutput importRideGroupOutput, StringBuilder sb, List<Object> appended) {
		sb.append(importRideGroupOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(importRideGroupOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importRideGroupOutput);
		serializeImportJobId(importRideGroupOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeImportJobId(ImportRideGroupOutput importRideGroupOutput, StringBuilder sb) {
		sb.append("importJobId=").append(importRideGroupOutput.importJobId == null ? "null" : importRideGroupOutput.importJobId);
	}
}
