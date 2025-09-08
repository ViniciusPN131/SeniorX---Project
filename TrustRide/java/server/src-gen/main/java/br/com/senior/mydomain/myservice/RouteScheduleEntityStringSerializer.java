/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

public class RouteScheduleEntityStringSerializer {
	
	public static final RouteScheduleEntityStringSerializer INSTANCE = new RouteScheduleEntityStringSerializer();
    
    public void serialize(RouteScheduleEntity routeSchedule, StringBuilder sb, List<Object> appended) {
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
		sb.append(", ").append(", ");
		sb.append(']');
	}
	
	protected void serializeId(RouteScheduleEntity routeSchedule, StringBuilder sb) {
		sb.append("id=").append(routeSchedule.getId() == null ? "null" : routeSchedule.getId());
	}
	
	protected void serializeRoute(RouteScheduleEntity routeSchedule, StringBuilder sb, List<Object> appended) {
		sb.append("route=<");
		if (routeSchedule.getRoute() == null) {
			sb.append("null");
		} else {
			routeSchedule.getRoute().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeDayOfWeek(RouteScheduleEntity routeSchedule, StringBuilder sb) {
		sb.append("dayOfWeek=").append(routeSchedule.getDayOfWeek() == null ? "null" : routeSchedule.getDayOfWeek());
	}
	
	protected void serializeDepartureTime(RouteScheduleEntity routeSchedule, StringBuilder sb) {
		sb.append("departureTime=").append(routeSchedule.getDepartureTime() == null ? "null" : routeSchedule.getDepartureTime());
	}
	
	protected void serializeReservations(RouteScheduleEntity routeSchedule, StringBuilder sb, List<Object> appended) {
		sb.append("reservations=<");
		if (routeSchedule.getReservations() == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = routeSchedule.getReservations().size() - 1;
			int i = 0;
			for (ReservationEntity item : routeSchedule.getReservations()) {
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
}
