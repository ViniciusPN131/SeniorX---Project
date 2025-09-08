package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkRouteOutputStringSerializer {
    
	public static final CreateBulkRouteOutputStringSerializer INSTANCE = new CreateBulkRouteOutputStringSerializer();
    
    public void serialize(CreateBulkRouteOutput createBulkRouteOutput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkRouteOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkRouteOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkRouteOutput);
		sb.append(']');
	}
	
}
