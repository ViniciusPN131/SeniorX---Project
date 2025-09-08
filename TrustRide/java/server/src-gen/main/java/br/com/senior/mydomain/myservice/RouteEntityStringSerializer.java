/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

public class RouteEntityStringSerializer {
	
	public static final RouteEntityStringSerializer INSTANCE = new RouteEntityStringSerializer();
    
    public void serialize(RouteEntity route, StringBuilder sb, List<Object> appended) {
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
		sb.append(", ").append(", ");
		sb.append(']');
	}
	
	protected void serializeId(RouteEntity route, StringBuilder sb) {
		sb.append("id=").append(route.getId() == null ? "null" : route.getId());
	}
	
	protected void serializeRideGroup(RouteEntity route, StringBuilder sb, List<Object> appended) {
		sb.append("rideGroup=<");
		if (route.getRideGroup() == null) {
			sb.append("null");
		} else {
			route.getRideGroup().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeDriver(RouteEntity route, StringBuilder sb, List<Object> appended) {
		sb.append("driver=<");
		if (route.getDriver() == null) {
			sb.append("null");
		} else {
			route.getDriver().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeOrigin(RouteEntity route, StringBuilder sb, List<Object> appended) {
		sb.append("origin=<");
		if (route.getOrigin() == null) {
			sb.append("null");
		} else {
			route.getOrigin().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeDirection(RouteEntity route, StringBuilder sb) {
		sb.append("direction=").append(route.getDirection() == null ? "null" : route.getDirection());
	}
	
	protected void serializeTotalSeats(RouteEntity route, StringBuilder sb) {
		sb.append("totalSeats=").append(route.getTotalSeats() == null ? "null" : route.getTotalSeats());
	}
	
	protected void serializeRouteSchedules(RouteEntity route, StringBuilder sb, List<Object> appended) {
		sb.append("routeSchedules=<");
		if (route.getRouteSchedules() == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = route.getRouteSchedules().size() - 1;
			int i = 0;
			for (RouteScheduleEntity item : route.getRouteSchedules()) {
				item.toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
				i++;
			}
			sb.append(']');
		}
		sb.append('>');
	}
	
	protected void serializeCreatedAt(RouteEntity route, StringBuilder sb) {
		sb.append("createdAt=").append(route.getCreatedAt() == null ? "null" : route.getCreatedAt());
	}
}
