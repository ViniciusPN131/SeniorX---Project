package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkRouteScheduleInputStringSerializer {
    
	public static final CreateBulkRouteScheduleInputStringSerializer INSTANCE = new CreateBulkRouteScheduleInputStringSerializer();
    
    public void serialize(CreateBulkRouteScheduleInput createBulkRouteScheduleInput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkRouteScheduleInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkRouteScheduleInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkRouteScheduleInput);
		serializeEntities(createBulkRouteScheduleInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEntities(CreateBulkRouteScheduleInput createBulkRouteScheduleInput, StringBuilder sb) {
		sb.append("entities=").append(createBulkRouteScheduleInput.entities == null ? "null" : createBulkRouteScheduleInput.entities);
	}
}
