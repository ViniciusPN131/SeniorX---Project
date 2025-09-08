package br.com.senior.mydomain.myservice;

import java.util.List;

public class FindValidationByUserIdOutputStringSerializer {
    
	public static final FindValidationByUserIdOutputStringSerializer INSTANCE = new FindValidationByUserIdOutputStringSerializer();
    
    public void serialize(FindValidationByUserIdOutput findValidationByUserIdOutput, StringBuilder sb, List<Object> appended) {
		sb.append(findValidationByUserIdOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(findValidationByUserIdOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(findValidationByUserIdOutput);
		serializeValidations(findValidationByUserIdOutput, sb, appended);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeValidations(FindValidationByUserIdOutput findValidationByUserIdOutput, StringBuilder sb, List<Object> appended) {
		sb.append("validations=<");
		if (findValidationByUserIdOutput.validations == null) {
			sb.append("null");
		} else {
			sb.append('[');
			int last = findValidationByUserIdOutput.validations.size() - 1;
			for (int i = 0; i <= last; i++) {
				findValidationByUserIdOutput.validations.get(i).toString(sb, appended);
				if (i < last) {
					sb.append(", ");
				}
			}
			sb.append(']');
		}
		sb.append('>');
	}
}
