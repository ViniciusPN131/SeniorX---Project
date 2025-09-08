package br.com.senior.mydomain.myservice;

import java.util.List;

public class ValidateReservationInputStringSerializer {
    
	public static final ValidateReservationInputStringSerializer INSTANCE = new ValidateReservationInputStringSerializer();
    
    public void serialize(ValidateReservationInput validateReservationInput, StringBuilder sb, List<Object> appended) {
		sb.append(validateReservationInput.getClass().getSimpleName()).append(" [");
		if (appended.contains(validateReservationInput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(validateReservationInput);
		serializeId(validateReservationInput, sb);
		sb.append(", ");
		serializeStatus(validateReservationInput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeId(ValidateReservationInput validateReservationInput, StringBuilder sb) {
		sb.append("id=").append(validateReservationInput.id == null ? "null" : validateReservationInput.id);
	}
	
	protected void serializeStatus(ValidateReservationInput validateReservationInput, StringBuilder sb) {
		sb.append("status=").append(validateReservationInput.status == null ? "null" : validateReservationInput.status);
	}
}
