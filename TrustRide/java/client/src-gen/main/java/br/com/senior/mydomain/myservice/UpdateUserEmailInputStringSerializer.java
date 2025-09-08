package br.com.senior.mydomain.myservice;

import java.util.List;

public class UpdateUserEmailInputStringSerializer {
    
	public static final UpdateUserEmailInputStringSerializer INSTANCE = new UpdateUserEmailInputStringSerializer();
    
    public void serialize(UpdateUserEmailInput updateUserEmailInput, StringBuilder sb, List<Object> appended) {
		sb.append(updateUserEmailInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(updateUserEmailInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(updateUserEmailInput);
		serializeAppUserId(updateUserEmailInput, sb);
		sb.append(", ");
		serializeNewEmail(updateUserEmailInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeAppUserId(UpdateUserEmailInput updateUserEmailInput, StringBuilder sb) {
		sb.append("appUserId=").append(updateUserEmailInput.appUserId == null ? "null" : updateUserEmailInput.appUserId);
	}
	
	protected void serializeNewEmail(UpdateUserEmailInput updateUserEmailInput, StringBuilder sb) {
		sb.append("newEmail=").append(updateUserEmailInput.newEmail == null ? "null" : updateUserEmailInput.newEmail);
	}
}
