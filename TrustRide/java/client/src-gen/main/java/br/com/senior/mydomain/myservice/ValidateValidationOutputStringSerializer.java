package br.com.senior.mydomain.myservice;

import java.util.List;

public class ValidateValidationOutputStringSerializer {
    
	public static final ValidateValidationOutputStringSerializer INSTANCE = new ValidateValidationOutputStringSerializer();
    
    public void serialize(ValidateValidationOutput validateValidationOutput, StringBuilder sb, List<Object> appended) {
		sb.append(validateValidationOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(validateValidationOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(validateValidationOutput);
		serializeAnswer(validateValidationOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeAnswer(ValidateValidationOutput validateValidationOutput, StringBuilder sb) {
		sb.append("answer=").append(validateValidationOutput.answer == null ? "null" : validateValidationOutput.answer);
	}
}
