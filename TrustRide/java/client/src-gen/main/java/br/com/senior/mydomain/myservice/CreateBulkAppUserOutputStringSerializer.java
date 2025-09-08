package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkAppUserOutputStringSerializer {
    
	public static final CreateBulkAppUserOutputStringSerializer INSTANCE = new CreateBulkAppUserOutputStringSerializer();
    
    public void serialize(CreateBulkAppUserOutput createBulkAppUserOutput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkAppUserOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkAppUserOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkAppUserOutput);
		sb.append(']');
	}
	
}
