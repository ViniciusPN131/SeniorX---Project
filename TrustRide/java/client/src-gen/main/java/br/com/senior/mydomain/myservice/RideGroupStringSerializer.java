package br.com.senior.mydomain.myservice;

import java.util.List;

public class RideGroupStringSerializer {
    
	public static final RideGroupStringSerializer INSTANCE = new RideGroupStringSerializer();
    
    public void serialize(RideGroup rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append(rideGroup.getClass().getSimpleName()).append(" [");
		if (appended.contains(rideGroup)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(rideGroup);
		serializeId(rideGroup, sb);
		sb.append(", ");
		serializeName(rideGroup, sb);
		sb.append(", ");
		serializeDestination(rideGroup, sb, appended);
		sb.append(", ");
		serializeAppUsers(rideGroup, sb, appended);
		sb.append(", ");
		serializeAdmin(rideGroup, sb, appended);
		sb.append(", ");
		serializeRoutes(rideGroup, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(RideGroup rideGroup, StringBuilder sb) {
		sb.append("id=").append(rideGroup.id == null ? "null" : rideGroup.id);
	}
	
	protected void serializeName(RideGroup rideGroup, StringBuilder sb) {
		sb.append("name=").append(rideGroup.name == null ? "null" : rideGroup.name);
	}
	
	protected void serializeDestination(RideGroup rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append("destination=<");
		if (rideGroup.destination == null) {
			sb.append("null");
		} else {
			rideGroup.destination.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeAppUsers(RideGroup rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append("appUsers=<");
		if (rideGroup.appUsers == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = rideGroup.appUsers.size() - 1;
			for (int i = 0; i <= last; i++) {
				rideGroup.appUsers.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
	
	protected void serializeAdmin(RideGroup rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append("admin=<");
		if (rideGroup.admin == null) {
			sb.append("null");
		} else {
			rideGroup.admin.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeRoutes(RideGroup rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append("routes=<");
		if (rideGroup.routes == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = rideGroup.routes.size() - 1;
			for (int i = 0; i <= last; i++) {
				rideGroup.routes.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
}
