package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkRouteScheduleOutputStringSerializer {
    
	public static final CreateBulkRouteScheduleOutputStringSerializer INSTANCE = new CreateBulkRouteScheduleOutputStringSerializer();
    
    public void serialize(CreateBulkRouteScheduleOutput createBulkRouteScheduleOutput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkRouteScheduleOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkRouteScheduleOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkRouteScheduleOutput);
		sb.append(']');
	}
	
}
