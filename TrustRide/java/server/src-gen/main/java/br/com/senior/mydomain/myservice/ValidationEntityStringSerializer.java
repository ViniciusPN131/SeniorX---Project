/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

public class ValidationEntityStringSerializer {
	
	public static final ValidationEntityStringSerializer INSTANCE = new ValidationEntityStringSerializer();
    
    public void serialize(ValidationEntity validation, StringBuilder sb, List<Object> appended) {
		sb.append(validation.getClass().getSimpleName()).append(" [");
		if (appended.contains(validation)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(validation);
		serializeId(validation, sb);
		sb.append(", ");
		serializeAppUser(validation, sb, appended);
		sb.append(", ");
		serializeValidation(validation, sb);
		sb.append(", ");
		serializeDocumentCode(validation, sb);
		sb.append(", ");
		serializeStatus(validation, sb);
		sb.append(", ");
		serializeValidationDate(validation, sb);
		sb.append(", ").append(", ");
		sb.append(']');
	}
	
	protected void serializeId(ValidationEntity validation, StringBuilder sb) {
		sb.append("id=").append(validation.getId() == null ? "null" : validation.getId());
	}
	
	protected void serializeAppUser(ValidationEntity validation, StringBuilder sb, List<Object> appended) {
		sb.append("appUser=<");
		if (validation.getAppUser() == null) {
			sb.append("null");
		} else {
			validation.getAppUser().toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeValidation(ValidationEntity validation, StringBuilder sb) {
		sb.append("validation=").append(validation.getValidation() == null ? "null" : validation.getValidation());
	}
	
	protected void serializeDocumentCode(ValidationEntity validation, StringBuilder sb) {
		sb.append("documentCode=").append(validation.getDocumentCode() == null ? "null" : validation.getDocumentCode());
	}
	
	protected void serializeStatus(ValidationEntity validation, StringBuilder sb) {
		sb.append("status=").append(validation.getStatus() == null ? "null" : validation.getStatus());
	}
	
	protected void serializeValidationDate(ValidationEntity validation, StringBuilder sb) {
		sb.append("validationDate=").append(validation.getValidationDate() == null ? "null" : validation.getValidationDate());
	}
}
