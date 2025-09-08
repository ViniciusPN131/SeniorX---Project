package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkValidationInputStringSerializer {
    
	public static final CreateBulkValidationInputStringSerializer INSTANCE = new CreateBulkValidationInputStringSerializer();
    
    public void serialize(CreateBulkValidationInput createBulkValidationInput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkValidationInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkValidationInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkValidationInput);
		serializeEntities(createBulkValidationInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEntities(CreateBulkValidationInput createBulkValidationInput, StringBuilder sb) {
		sb.append("entities=").append(createBulkValidationInput.entities == null ? "null" : createBulkValidationInput.entities);
	}
}
