package br.com.senior.mydomain.myservice;

import java.util.List;

public class ReservationStringSerializer {
    
	public static final ReservationStringSerializer INSTANCE = new ReservationStringSerializer();
    
    public void serialize(Reservation reservation, StringBuilder sb, List<Object> appended) {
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
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(Reservation reservation, StringBuilder sb) {
		sb.append("id=").append(reservation.id == null ? "null" : reservation.id);
	}
	
	protected void serializeRouteSchedule(Reservation reservation, StringBuilder sb, List<Object> appended) {
		sb.append("routeSchedule=<");
		if (reservation.routeSchedule == null) {
			sb.append("null");
		} else {
			reservation.routeSchedule.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializePassenger(Reservation reservation, StringBuilder sb, List<Object> appended) {
		sb.append("passenger=<");
		if (reservation.passenger == null) {
			sb.append("null");
		} else {
			reservation.passenger.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeStatus(Reservation reservation, StringBuilder sb) {
		sb.append("status=").append(reservation.status == null ? "null" : reservation.status);
	}
	
	protected void serializePickupPoint(Reservation reservation, StringBuilder sb, List<Object> appended) {
		sb.append("pickupPoint=<");
		if (reservation.pickupPoint == null) {
			sb.append("null");
		} else {
			reservation.pickupPoint.toString(sb, appended);
		}
		sb.append('>');
	}
}
