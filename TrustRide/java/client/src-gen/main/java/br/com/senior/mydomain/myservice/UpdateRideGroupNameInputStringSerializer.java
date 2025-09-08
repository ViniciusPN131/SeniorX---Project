package br.com.senior.mydomain.myservice;

import java.util.List;

public class UpdateRideGroupNameInputStringSerializer {
    
	public static final UpdateRideGroupNameInputStringSerializer INSTANCE = new UpdateRideGroupNameInputStringSerializer();
    
    public void serialize(UpdateRideGroupNameInput updateRideGroupNameInput, StringBuilder sb, List<Object> appended) {
		sb.append(updateRideGroupNameInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(updateRideGroupNameInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(updateRideGroupNameInput);
		serializeRideGroupId(updateRideGroupNameInput, sb);
		sb.append(", ");
		serializeNewName(updateRideGroupNameInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeRideGroupId(UpdateRideGroupNameInput updateRideGroupNameInput, StringBuilder sb) {
		sb.append("rideGroupId=").append(updateRideGroupNameInput.rideGroupId == null ? "null" : updateRideGroupNameInput.rideGroupId);
	}
	
	protected void serializeNewName(UpdateRideGroupNameInput updateRideGroupNameInput, StringBuilder sb) {
		sb.append("newName=").append(updateRideGroupNameInput.newName == null ? "null" : updateRideGroupNameInput.newName);
	}
}
