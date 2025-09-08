package br.com.senior.mydomain.myservice;

import java.util.List;

public class CreateBulkRouteInputStringSerializer {
    
	public static final CreateBulkRouteInputStringSerializer INSTANCE = new CreateBulkRouteInputStringSerializer();
    
    public void serialize(CreateBulkRouteInput createBulkRouteInput, StringBuilder sb, List<Object> appended) {
		sb.append(createBulkRouteInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(createBulkRouteInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(createBulkRouteInput);
		serializeEntities(createBulkRouteInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeEntities(CreateBulkRouteInput createBulkRouteInput, StringBuilder sb) {
		sb.append("entities=").append(createBulkRouteInput.entities == null ? "null" : createBulkRouteInput.entities);
	}
}
