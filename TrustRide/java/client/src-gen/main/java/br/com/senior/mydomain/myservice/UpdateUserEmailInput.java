package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;


public class UpdateUserEmailInput {
    
    @NotNull(message = "appUserId is required")
    public String appUserId;
    
    @NotNull(message = "newEmail is required")
    public String newEmail;
    
    
    public UpdateUserEmailInput() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public UpdateUserEmailInput(String appUserId, String newEmail) {
        this.appUserId = appUserId;
        this.newEmail = newEmail;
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
        if (appUserId != null) {
            ret = 31 * ret + appUserId.hashCode();
        }
        if (newEmail != null) {
            ret = 31 * ret + newEmail.hashCode();
        }
        return ret;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateUserEmailInput)) {
            return false;
        }
        UpdateUserEmailInput other = (UpdateUserEmailInput) obj;
        if ((appUserId == null) != (other.appUserId == null)) {
            return false;
        }
        if ((appUserId != null) && !appUserId.equals(other.appUserId)) {
            return false;
        }
        if ((newEmail == null) != (other.newEmail == null)) {
            return false;
        }
        if ((newEmail != null) && !newEmail.equals(other.newEmail)) {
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
    	UpdateUserEmailInputStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
}
