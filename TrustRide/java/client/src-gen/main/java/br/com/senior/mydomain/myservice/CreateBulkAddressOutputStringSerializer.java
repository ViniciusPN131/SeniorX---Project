package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkAddressOutputStringSerializer {
    
	public static final CreateBulkAddressOutputStringSerializer INSTANCE = new CreateBulkAddressOutputStringSerializer();
    
    public void serialize(CreateBulkAddressOutput createBulkAddressOutput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkAddressOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkAddressOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkAddressOutput);
		sb.append(']');
	}
	
}
