package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotEmpty;
import javax.validation.Valid;


public class FindValidationByUserIdOutput {
    
    @NotEmpty(message = "validations is required, at least one value must be present")
    @Valid
    public java.util.List<Validation> validations;
    
    
    public FindValidationByUserIdOutput() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public FindValidationByUserIdOutput(java.util.List<Validation> validations) {
        this.validations = validations;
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
        if (validations != null) {
            ret = 31 * ret + validations.hashCode();
        }
        return ret;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FindValidationByUserIdOutput)) {
            return false;
        }
        FindValidationByUserIdOutput other = (FindValidationByUserIdOutput) obj;
        if ((validations == null) != (other.validations == null)) {
            return false;
        }
        if ((validations != null) && !validations.equals(other.validations)) {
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
    	FindValidationByUserIdOutputStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
}
