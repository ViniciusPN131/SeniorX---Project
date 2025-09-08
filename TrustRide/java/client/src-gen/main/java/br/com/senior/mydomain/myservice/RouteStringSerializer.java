package br.com.senior.mydomain.myservice;

import java.util.List;

public class RouteStringSerializer {
    
	public static final RouteStringSerializer INSTANCE = new RouteStringSerializer();
    
    public void serialize(Route route, StringBuilder sb, List<Object> appended) {
		sb.append(route.getClass().getSimpleName()).append(" [");
		if (appended.contains(route)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(route);
		serializeId(route, sb);
		sb.append(", ");
		serializeRideGroup(route, sb, appended);
		sb.append(", ");
		serializeDriver(route, sb, appended);
		sb.append(", ");
		serializeOrigin(route, sb, appended);
		sb.append(", ");
		serializeDirection(route, sb);
		sb.append(", ");
		serializeTotalSeats(route, sb);
		sb.append(", ");
		serializeRouteSchedules(route, sb, appended);
		sb.append(", ");
		serializeCreatedAt(route, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(Route route, StringBuilder sb) {
		sb.append("id=").append(route.id == null ? "null" : route.id);
	}
	
	protected void serializeRideGroup(Route route, StringBuilder sb, List<Object> appended) {
		sb.append("rideGroup=<");
		if (route.rideGroup == null) {
			sb.append("null");
		} else {
			route.rideGroup.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeDriver(Route route, StringBuilder sb, List<Object> appended) {
		sb.append("driver=<");
		if (route.driver == null) {
			sb.append("null");
		} else {
			route.driver.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeOrigin(Route route, StringBuilder sb, List<Object> appended) {
		sb.append("origin=<");
		if (route.origin == null) {
			sb.append("null");
		} else {
			route.origin.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeDirection(Route route, StringBuilder sb) {
		sb.append("direction=").append(route.direction == null ? "null" : route.direction);
	}
	
	protected void serializeTotalSeats(Route route, StringBuilder sb) {
		sb.append("totalSeats=").append(route.totalSeats == null ? "null" : route.totalSeats);
	}
	
	protected void serializeRouteSchedules(Route route, StringBuilder sb, List<Object> appended) {
		sb.append("routeSchedules=<");
		if (route.routeSchedules == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = route.routeSchedules.size() - 1;
			for (int i = 0; i <= last; i++) {
				route.routeSchedules.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
	
	protected void serializeCreatedAt(Route route, StringBuilder sb) {
		sb.append("createdAt=").append(route.createdAt == null ? "null" : route.createdAt);
	}
}
