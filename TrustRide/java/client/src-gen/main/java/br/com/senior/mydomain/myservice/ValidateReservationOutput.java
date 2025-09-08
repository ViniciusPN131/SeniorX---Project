package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;


public class ValidateReservationOutput {
    
    @NotNull(message = "answer is required")
    public String answer;
    
    
    public ValidateReservationOutput() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public ValidateReservationOutput(String answer) {
        this.answer = answer;
    }
    
    public void validate() {
        validate(true);
    }
    
    public void validate(boolean required) {
        validate(null, required);
    }
    
    public void validate(Map<String, Object> headers, boolean required) {
    	validate(headers, required, new ArrayList<>());
    }
    
    public void validate(Map<String, Object> headers, boolean required, List<Object> validated) {
    	MyServiceValidator.validate(this, headers, required, validated);
    }
    @Override
    public int hashCode() {
        int ret = 1;
        if (answer != null) {
            ret = 31 * ret + answer.hashCode();
        }
        return ret;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ValidateReservationOutput)) {
            return false;
        }
        ValidateReservationOutput other = (ValidateReservationOutput) obj;
        if ((answer == null) != (other.answer == null)) {
            return false;
        }
        if ((answer != null) && !answer.equals(other.answer)) {
            return false;
        }
        return true;
    }
    
    @Override
    public String toString() {
    	StringBuilder sb = new StringBuilder();
    	toString(sb, new ArrayList<>());
    	return sb.toString();
    }
    
    public void toString(StringBuilder sb, List<Object> appended) {
    	ValidateReservationOutputStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
}
