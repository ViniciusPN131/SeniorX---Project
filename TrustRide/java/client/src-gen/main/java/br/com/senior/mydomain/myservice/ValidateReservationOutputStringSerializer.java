package br.com.senior.mydomain.myservice;

import java.util.List;

public class ValidateReservationOutputStringSerializer {
    
	public static final ValidateReservationOutputStringSerializer INSTANCE = new ValidateReservationOutputStringSerializer();
    
    public void serialize(ValidateReservationOutput validateReservationOutput, StringBuilder sb, List<Object> appended) {
		sb.append(validateReservationOutput.getClass().getSimpleName()).append(" [");
		if (appended.contains(validateReservationOutput)) {
			sb.append("<Previously appended object>").append(']');
			return;
		}
		appended.add(validateReservationOutput);
		serializeAnswer(validateReservationOutput, sb);
		sb.append(", ");
		sb.append(']');
	}
	
	protected void serializeAnswer(ValidateReservationOutput validateReservationOutput, StringBuilder sb) {
		sb.append("answer=").append(validateReservationOutput.answer == null ? "null" : validateReservationOutput.answer);
	}
}
