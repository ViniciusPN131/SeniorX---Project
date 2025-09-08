package br.com.senior.mydomain.myservice;

import java.util.List;

public class AppUserStringSerializer {
    
	public static final AppUserStringSerializer INSTANCE = new AppUserStringSerializer();
    
    public void serialize(AppUser appUser, StringBuilder sb, List<Object> appended) {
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
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(AppUser appUser, StringBuilder sb) {
		sb.append("id=").append(appUser.id == null ? "null" : appUser.id);
	}
	
	protected void serializeName(AppUser appUser, StringBuilder sb) {
		sb.append("name=").append(appUser.name == null ? "null" : appUser.name);
	}
	
	protected void serializeEmail(AppUser appUser, StringBuilder sb) {
		sb.append("email=").append(appUser.email == null ? "null" : appUser.email);
	}
	
	protected void serializePassword(AppUser appUser, StringBuilder sb) {
		sb.append("appUser.password=<omitted secret value>");
	}
	
	protected void serializeRideGroups(AppUser appUser, StringBuilder sb, List<Object> appended) {
		sb.append("rideGroups=<");
		if (appUser.rideGroups == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = appUser.rideGroups.size() - 1;
			for (int i = 0; i <= last; i++) {
				appUser.rideGroups.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
	
	protected void serializeDocuments(AppUser appUser, StringBuilder sb, List<Object> appended) {
		sb.append("documents=<");
		if (appUser.documents == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = appUser.documents.size() - 1;
			for (int i = 0; i <= last; i++) {
				appUser.documents.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
	
	protected void serializeRoutes(AppUser appUser, StringBuilder sb, List<Object> appended) {
		sb.append("routes=<");
		if (appUser.routes == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = appUser.routes.size() - 1;
			for (int i = 0; i <= last; i++) {
				appUser.routes.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
	
	protected void serializeReservations(AppUser appUser, StringBuilder sb, List<Object> appended) {
		sb.append("reservations=<");
		if (appUser.reservations == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = appUser.reservations.size() - 1;
			for (int i = 0; i <= last; i++) {
				appUser.reservations.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
}
