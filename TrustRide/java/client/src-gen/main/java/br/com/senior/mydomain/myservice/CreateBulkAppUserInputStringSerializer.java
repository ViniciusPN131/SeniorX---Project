package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkAppUserInputStringSerializer {
    
	public static final CreateBulkAppUserInputStringSerializer INSTANCE = new CreateBulkAppUserInputStringSerializer();
    
    public void serialize(CreateBulkAppUserInput createBulkAppUserInput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkAppUserInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkAppUserInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkAppUserInput);
		serializeEntities(createBulkAppUserInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEntities(CreateBulkAppUserInput createBulkAppUserInput, StringBuilder sb) {
		sb.append("entities=").append(createBulkAppUserInput.entities == null ? "null" : createBulkAppUserInput.entities);
	}
}
