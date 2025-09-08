package br.com.senior.mydomain.myservice;

import java.util.List;

public class ValidationStringSerializer {
    
	public static final ValidationStringSerializer INSTANCE = new ValidationStringSerializer();
    
    public void serialize(Validation validation, StringBuilder sb, List<Object> appended) {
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
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(Validation validation, StringBuilder sb) {
		sb.append("id=").append(validation.id == null ? "null" : validation.id);
	}
	
	protected void serializeAppUser(Validation validation, StringBuilder sb, List<Object> appended) {
		sb.append("appUser=<");
		if (validation.appUser == null) {
			sb.append("null");
		} else {
			validation.appUser.toString(sb, appended);
		}
		sb.append('>');
	}
	
	protected void serializeValidation(Validation validation, StringBuilder sb) {
		sb.append("validation=").append(validation.validation == null ? "null" : validation.validation);
	}
	
	protected void serializeDocumentCode(Validation validation, StringBuilder sb) {
		sb.append("documentCode=").append(validation.documentCode == null ? "null" : validation.documentCode);
	}
	
	protected void serializeStatus(Validation validation, StringBuilder sb) {
		sb.append("status=").append(validation.status == null ? "null" : validation.status);
	}
	
	protected void serializeValidationDate(Validation validation, StringBuilder sb) {
		sb.append("validationDate=").append(validation.validationDate == null ? "null" : validation.validationDate);
	}
}
