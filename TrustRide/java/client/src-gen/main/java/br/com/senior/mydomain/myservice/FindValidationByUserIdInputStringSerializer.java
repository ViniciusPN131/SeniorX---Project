package br.com.senior.mydomain.myservice;

import java.util.List;

public class FindValidationByUserIdInputStringSerializer {
    
	public static final FindValidationByUserIdInputStringSerializer INSTANCE = new FindValidationByUserIdInputStringSerializer();
    
    public void serialize(FindValidationByUserIdInput findValidationByUserIdInput, StringBuilder sb, List<Object> appended) {
		sb.append(findValidationByUserIdInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(findValidationByUserIdInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(findValidationByUserIdInput);
		serializeUserId(findValidationByUserIdInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeUserId(FindValidationByUserIdInput findValidationByUserIdInput, StringBuilder sb) {
		sb.append("userId=").append(findValidationByUserIdInput.userId == null ? "null" : findValidationByUserIdInput.userId);
	}
}
