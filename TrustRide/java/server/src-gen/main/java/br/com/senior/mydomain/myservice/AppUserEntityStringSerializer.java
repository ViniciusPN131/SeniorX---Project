/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

public class AppUserEntityStringSerializer {
	
	public static final AppUserEntityStringSerializer INSTANCE = new AppUserEntityStringSerializer();
    
    public void serialize(AppUserEntity appUser, StringBuilder sb, List<Object> appended) {
		sb.append(appUser.getClass().getSimpleName()).append(" [");
		if (appended.contains(appUser)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(appUser);
		serializeId(appUser, sb);
		sb.append(", ");
		serializeName(appUser, sb);
		sb.append(", ");
		serializeEmail(appUser, sb);
		sb.append(", ");
		serializePassword(appUser, sb);
		sb.append(", ");
		serializeRideGroups(appUser, sb, appended);
		sb.append(", ");
		serializeDocuments(appUser, sb, appended);
		sb.append(", ");
		serializeRoutes(appUser, sb, appended);
		sb.append(", ");
		serializeReservations(appUser, sb, appended);
		sb.append(", ").append(", ");
		sb.append(']');
	}
	
	protected void serializeId(AppUserEntity appUser, StringBuilder sb) {
		sb.append("id=").append(appUser.getId() == null ? "null" : appUser.getId());
	}
	
	protected void serializeName(AppUserEntity appUser, StringBuilder sb) {
		sb.append("name=").append(appUser.getName() == null ? "null" : appUser.getName());
	}
	
	protected void serializeEmail(AppUserEntity appUser, StringBuilder sb) {
		sb.append("email=").append(appUser.getEmail() == null ? "null" : appUser.getEmail());
	}
	
	protected void serializePassword(AppUserEntity appUser, StringBuilder sb) {
		sb.append("appUser.password=<omitted secret value>");
	}
	
	protected void serializeRideGroups(AppUserEntity appUser, StringBuilder sb, List<Object> appended) {
		sb.append("rideGroups=<");
		if (appUser.getRideGroups() == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = appUser.getRideGroups().size() - 1;
			int i = 0;
			for (RideGroupEntity item : appUser.getRideGroups()) {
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
	
	protected void serializeDocuments(AppUserEntity appUser, StringBuilder sb, List<Object> appended) {
		sb.append("documents=<");
		if (appUser.getDocuments() == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = appUser.getDocuments().size() - 1;
			int i = 0;
			for (ValidationEntity item : appUser.getDocuments()) {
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
	
	protected void serializeRoutes(AppUserEntity appUser, StringBuilder sb, List<Object> appended) {
		sb.append("routes=<");
		if (appUser.getRoutes() == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = appUser.getRoutes().size() - 1;
			int i = 0;
			for (RouteEntity item : appUser.getRoutes()) {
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
	
	protected void serializeReservations(AppUserEntity appUser, StringBuilder sb, List<Object> appended) {
		sb.append("reservations=<");
		if (appUser.getReservations() == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = appUser.getReservations().size() - 1;
			int i = 0;
			for (ReservationEntity item : appUser.getReservations()) {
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
