package br.com.senior.mydomain.myservice;

import java.util.List;

public class UpdateUserEmailOutputStringSerializer {
    
	public static final UpdateUserEmailOutputStringSerializer INSTANCE = new UpdateUserEmailOutputStringSerializer();
    
    public void serialize(UpdateUserEmailOutput updateUserEmailOutput, StringBuilder sb, List<Object> appended) {
		sb.append(updateUserEmailOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(updateUserEmailOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(updateUserEmailOutput);
		serializeNewAppUser(updateUserEmailOutput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeNewAppUser(UpdateUserEmailOutput updateUserEmailOutput, StringBuilder sb, List<Object> appended) {
		sb.append("newAppUser=<");
		if (updateUserEmailOutput.newAppUser == null) {
			sb.append("null");
		} else {
			updateUserEmailOutput.newAppUser.toString(sb, appended);
		}
		sb.append('>');
	}
}
