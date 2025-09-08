package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkAddressInputStringSerializer {
    
	public static final CreateBulkAddressInputStringSerializer INSTANCE = new CreateBulkAddressInputStringSerializer();
    
    public void serialize(CreateBulkAddressInput createBulkAddressInput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkAddressInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkAddressInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkAddressInput);
		serializeEntities(createBulkAddressInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEntities(CreateBulkAddressInput createBulkAddressInput, StringBuilder sb) {
		sb.append("entities=").append(createBulkAddressInput.entities == null ? "null" : createBulkAddressInput.entities);
	}
}
