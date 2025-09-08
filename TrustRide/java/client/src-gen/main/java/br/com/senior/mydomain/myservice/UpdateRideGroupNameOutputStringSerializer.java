package br.com.senior.mydomain.myservice;

import java.util.List;

public class UpdateRideGroupNameOutputStringSerializer {
    
	public static final UpdateRideGroupNameOutputStringSerializer INSTANCE = new UpdateRideGroupNameOutputStringSerializer();
    
    public void serialize(UpdateRideGroupNameOutput updateRideGroupNameOutput, StringBuilder sb, List<Object> appended) {
		sb.append(updateRideGroupNameOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(updateRideGroupNameOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(updateRideGroupNameOutput);
		serializeNewRideGroup(updateRideGroupNameOutput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeNewRideGroup(UpdateRideGroupNameOutput updateRideGroupNameOutput, StringBuilder sb, List<Object> appended) {
		sb.append("newRideGroup=<");
		if (updateRideGroupNameOutput.newRideGroup == null) {
			sb.append("null");
		} else {
			updateRideGroupNameOutput.newRideGroup.toString(sb, appended);
		}
		sb.append('>');
	}
}
