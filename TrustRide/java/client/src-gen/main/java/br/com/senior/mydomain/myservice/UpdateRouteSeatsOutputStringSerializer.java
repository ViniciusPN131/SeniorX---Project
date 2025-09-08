package br.com.senior.mydomain.myservice;

import java.util.List;

public class UpdateRouteSeatsOutputStringSerializer {
    
	public static final UpdateRouteSeatsOutputStringSerializer INSTANCE = new UpdateRouteSeatsOutputStringSerializer();
    
    public void serialize(UpdateRouteSeatsOutput updateRouteSeatsOutput, StringBuilder sb, List<Object> appended) {
		sb.append(updateRouteSeatsOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(updateRouteSeatsOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(updateRouteSeatsOutput);
		serializeNewRoute(updateRouteSeatsOutput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeNewRoute(UpdateRouteSeatsOutput updateRouteSeatsOutput, StringBuilder sb, List<Object> appended) {
		sb.append("newRoute=<");
		if (updateRouteSeatsOutput.newRoute == null) {
			sb.append("null");
		} else {
			updateRouteSeatsOutput.newRoute.toString(sb, appended);
		}
		sb.append('>');
	}
}
