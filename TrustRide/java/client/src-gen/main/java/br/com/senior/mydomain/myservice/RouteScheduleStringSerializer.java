package br.com.senior.mydomain.myservice;

import java.util.List;

public class RouteScheduleStringSerializer {
    
	public static final RouteScheduleStringSerializer INSTANCE = new RouteScheduleStringSerializer();
    
    public void serialize(RouteSchedule routeSchedule, StringBuilder sb, List<Object> appended) {
		sb.append(routeSchedule.getClass().getSimpleName()).append(" [");
		if (appended.contains(routeSchedule)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(routeSchedule);
		serializeId(routeSchedule, sb);
		sb.append(", ");
		serializeRoute(routeSchedule, sb, appended);
		sb.append(", ");
		serializeDayOfWeek(routeSchedule, sb);
		sb.append(", ");
		serializeDepartureTime(routeSchedule, sb);
		sb.append(", ");
		serializeReservations(routeSchedule, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(RouteSchedule routeSchedule, StringBuilder sb) {
		sb.append("id=").append(routeSchedule.id == null ? "null" : routeSchedule.id);
	}
	
	protected void serializeRoute(RouteSchedule routeSchedule, StringBuilder sb, List<Object> appended) {
		sb.append("route=<");
		if (routeSchedule.route == null) {
			sb.append("null");
		} else {
			routeSchedule.route.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeDayOfWeek(RouteSchedule routeSchedule, StringBuilder sb) {
		sb.append("dayOfWeek=").append(routeSchedule.dayOfWeek == null ? "null" : routeSchedule.dayOfWeek);
	}
	
	protected void serializeDepartureTime(RouteSchedule routeSchedule, StringBuilder sb) {
		sb.append("departureTime=").append(routeSchedule.departureTime == null ? "null" : routeSchedule.departureTime);
	}
	
	protected void serializeReservations(RouteSchedule routeSchedule, StringBuilder sb, List<Object> appended) {
		sb.append("reservations=<");
		if (routeSchedule.reservations == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = routeSchedule.reservations.size() - 1;
			for (int i = 0; i <= last; i++) {
				routeSchedule.reservations.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
}
