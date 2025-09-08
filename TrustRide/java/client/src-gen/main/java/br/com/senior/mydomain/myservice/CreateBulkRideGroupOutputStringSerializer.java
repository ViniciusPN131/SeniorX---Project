package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkRideGroupOutputStringSerializer {
    
	public static final CreateBulkRideGroupOutputStringSerializer INSTANCE = new CreateBulkRideGroupOutputStringSerializer();
    
    public void serialize(CreateBulkRideGroupOutput createBulkRideGroupOutput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkRideGroupOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkRideGroupOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkRideGroupOutput);
		sb.append(']');
	}
	
}
