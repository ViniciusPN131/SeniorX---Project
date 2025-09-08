/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

public class ReservationEntityStringSerializer {
	
	public static final ReservationEntityStringSerializer INSTANCE = new ReservationEntityStringSerializer();
    
    public void serialize(ReservationEntity reservation, StringBuilder sb, List<Object> appended) {
		sb.append(reservation.getClass().getSimpleName()).append(" [");
		if (appended.contains(reservation)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(reservation);
		serializeId(reservation, sb);
		sb.append(", ");
		serializeRouteSchedule(reservation, sb, appended);
		sb.append(", ");
		serializePassenger(reservation, sb, appended);
		sb.append(", ");
		serializeStatus(reservation, sb);
		sb.append(", ");
		serializePickupPoint(reservation, sb, appended);
		sb.append(", ").append(", ");
		sb.append(']');
	}
	
	protected void serializeId(ReservationEntity reservation, StringBuilder sb) {
		sb.append("id=").append(reservation.getId() == null ? "null" : reservation.getId());
	}
	
	protected void serializeRouteSchedule(ReservationEntity reservation, StringBuilder sb, List<Object> appended) {
		sb.append("routeSchedule=<");
		if (reservation.getRouteSchedule() == null) {
			sb.append("null");
		} else {
			reservation.getRouteSchedule().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializePassenger(ReservationEntity reservation, StringBuilder sb, List<Object> appended) {
		sb.append("passenger=<");
		if (reservation.getPassenger() == null) {
			sb.append("null");
		} else {
			reservation.getPassenger().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeStatus(ReservationEntity reservation, StringBuilder sb) {
		sb.append("status=").append(reservation.getStatus() == null ? "null" : reservation.getStatus());
	}
	
	protected void serializePickupPoint(ReservationEntity reservation, StringBuilder sb, List<Object> appended) {
		sb.append("pickupPoint=<");
		if (reservation.getPickupPoint() == null) {
			sb.append("null");
		} else {
			reservation.getPickupPoint().toString(sb, appended);
		}
		sb.append('>');
	}
}
