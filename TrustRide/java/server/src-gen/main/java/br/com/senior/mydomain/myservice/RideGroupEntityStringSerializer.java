/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

public class RideGroupEntityStringSerializer {
	
	public static final RideGroupEntityStringSerializer INSTANCE = new RideGroupEntityStringSerializer();
    
    public void serialize(RideGroupEntity rideGroup, StringBuilder sb, List<Object> appended) {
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
		sb.append(", ").append(", ");
		sb.append(']');
	}
	
	protected void serializeId(RideGroupEntity rideGroup, StringBuilder sb) {
		sb.append("id=").append(rideGroup.getId() == null ? "null" : rideGroup.getId());
	}
	
	protected void serializeName(RideGroupEntity rideGroup, StringBuilder sb) {
		sb.append("name=").append(rideGroup.getName() == null ? "null" : rideGroup.getName());
	}
	
	protected void serializeDestination(RideGroupEntity rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append("destination=<");
		if (rideGroup.getDestination() == null) {
			sb.append("null");
		} else {
			rideGroup.getDestination().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeAppUsers(RideGroupEntity rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append("appUsers=<");
		if (rideGroup.getAppUsers() == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = rideGroup.getAppUsers().size() - 1;
			int i = 0;
			for (AppUserEntity item : rideGroup.getAppUsers()) {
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
	
	protected void serializeAdmin(RideGroupEntity rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append("admin=<");
		if (rideGroup.getAdmin() == null) {
			sb.append("null");
		} else {
			rideGroup.getAdmin().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeRoutes(RideGroupEntity rideGroup, StringBuilder sb, List<Object> appended) {
		sb.append("routes=<");
		if (rideGroup.getRoutes() == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = rideGroup.getRoutes().size() - 1;
			int i = 0;
			for (RouteEntity item : rideGroup.getRoutes()) {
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
