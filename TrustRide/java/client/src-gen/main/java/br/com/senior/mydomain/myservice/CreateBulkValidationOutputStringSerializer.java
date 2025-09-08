package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkValidationOutputStringSerializer {
    
	public static final CreateBulkValidationOutputStringSerializer INSTANCE = new CreateBulkValidationOutputStringSerializer();
    
    public void serialize(CreateBulkValidationOutput createBulkValidationOutput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkValidationOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkValidationOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkValidationOutput);
		sb.append(']');
	}
	
}
