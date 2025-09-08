package br.com.senior.mydomain.myservice;

import java.util.List;

public class ImportAppUserOutputStringSerializer {
    
	public static final ImportAppUserOutputStringSerializer INSTANCE = new ImportAppUserOutputStringSerializer();
    
    public void serialize(ImportAppUserOutput importAppUserOutput, StringBuilder sb, List<Object> appended) {
		sb.append(importAppUserOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(importAppUserOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(importAppUserOutput);
		serializeImportJobId(importAppUserOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeImportJobId(ImportAppUserOutput importAppUserOutput, StringBuilder sb) {
		sb.append("importJobId=").append(importAppUserOutput.importJobId == null ? "null" : importAppUserOutput.importJobId);
	}
}
