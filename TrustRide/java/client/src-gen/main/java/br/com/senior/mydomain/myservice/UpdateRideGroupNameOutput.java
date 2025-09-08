package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;
import javax.validation.Valid;


public class UpdateRideGroupNameOutput {
    
    @NotNull(message = "newRideGroup is required")
    @Valid
    public RideGroup newRideGroup;
    
    
    public UpdateRideGroupNameOutput() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public UpdateRideGroupNameOutput(RideGroup newRideGroup) {
        this.newRideGroup = newRideGroup;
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
        if (newRideGroup != null) {
            ret = 31 * ret + newRideGroup.hashCode();
        }
        return ret;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateRideGroupNameOutput)) {
            return false;
        }
        UpdateRideGroupNameOutput other = (UpdateRideGroupNameOutput) obj;
        if ((newRideGroup == null) != (other.newRideGroup == null)) {
            return false;
        }
        if ((newRideGroup != null) && !newRideGroup.equals(other.newRideGroup)) {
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
    	UpdateRideGroupNameOutputStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
}
