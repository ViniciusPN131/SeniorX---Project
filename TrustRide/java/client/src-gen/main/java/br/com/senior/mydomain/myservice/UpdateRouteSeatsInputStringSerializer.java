package br.com.senior.mydomain.myservice;

import java.util.List;

public class UpdateRouteSeatsInputStringSerializer {
    
	public static final UpdateRouteSeatsInputStringSerializer INSTANCE = new UpdateRouteSeatsInputStringSerializer();
    
    public void serialize(UpdateRouteSeatsInput updateRouteSeatsInput, StringBuilder sb, List<Object> appended) {
		sb.append(updateRouteSeatsInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(updateRouteSeatsInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(updateRouteSeatsInput);
		serializeRouteId(updateRouteSeatsInput, sb);
		sb.append(", ");
		serializeNewTotalSeats(updateRouteSeatsInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeRouteId(UpdateRouteSeatsInput updateRouteSeatsInput, StringBuilder sb) {
		sb.append("routeId=").append(updateRouteSeatsInput.routeId == null ? "null" : updateRouteSeatsInput.routeId);
	}
	
	protected void serializeNewTotalSeats(UpdateRouteSeatsInput updateRouteSeatsInput, StringBuilder sb) {
		sb.append("newTotalSeats=").append(updateRouteSeatsInput.newTotalSeats == null ? "null" : updateRouteSeatsInput.newTotalSeats);
	}
}
