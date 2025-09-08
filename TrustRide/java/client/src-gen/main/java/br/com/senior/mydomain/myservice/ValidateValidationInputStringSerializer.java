package br.com.senior.mydomain.myservice;

import java.util.List;

public class ValidateValidationInputStringSerializer {
    
	public static final ValidateValidationInputStringSerializer INSTANCE = new ValidateValidationInputStringSerializer();
    
    public void serialize(ValidateValidationInput validateValidationInput, StringBuilder sb, List<Object> appended) {
		sb.append(validateValidationInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(validateValidationInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(validateValidationInput);
		serializeId(validateValidationInput, sb);
		sb.append(", ");
		serializeStatus(validateValidationInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(ValidateValidationInput validateValidationInput, StringBuilder sb) {
		sb.append("id=").append(validateValidationInput.id == null ? "null" : validateValidationInput.id);
	}
	
	protected void serializeStatus(ValidateValidationInput validateValidationInput, StringBuilder sb) {
		sb.append("status=").append(validateValidationInput.status == null ? "null" : validateValidationInput.status);
	}
}
