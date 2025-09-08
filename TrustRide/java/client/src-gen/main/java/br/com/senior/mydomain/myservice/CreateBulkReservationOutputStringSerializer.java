package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkReservationOutputStringSerializer {
    
	public static final CreateBulkReservationOutputStringSerializer INSTANCE = new CreateBulkReservationOutputStringSerializer();
    
    public void serialize(CreateBulkReservationOutput createBulkReservationOutput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkReservationOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkReservationOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkReservationOutput);
		sb.append(']');
	}
	
}
