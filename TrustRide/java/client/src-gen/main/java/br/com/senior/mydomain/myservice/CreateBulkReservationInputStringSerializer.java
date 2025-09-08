package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkReservationInputStringSerializer {
    
	public static final CreateBulkReservationInputStringSerializer INSTANCE = new CreateBulkReservationInputStringSerializer();
    
    public void serialize(CreateBulkReservationInput createBulkReservationInput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkReservationInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkReservationInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkReservationInput);
		serializeEntities(createBulkReservationInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEntities(CreateBulkReservationInput createBulkReservationInput, StringBuilder sb) {
		sb.append("entities=").append(createBulkReservationInput.entities == null ? "null" : createBulkReservationInput.entities);
	}
}
