package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkRideGroupInputStringSerializer {
    
	public static final CreateBulkRideGroupInputStringSerializer INSTANCE = new CreateBulkRideGroupInputStringSerializer();
    
    public void serialize(CreateBulkRideGroupInput createBulkRideGroupInput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkRideGroupInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkRideGroupInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkRideGroupInput);
		serializeEntities(createBulkRideGroupInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEntities(CreateBulkRideGroupInput createBulkRideGroupInput, StringBuilder sb) {
		sb.append("entities=").append(createBulkRideGroupInput.entities == null ? "null" : createBulkRideGroupInput.entities);
	}
}
