package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;
import javax.validation.Valid;


public class UpdateRouteSeatsOutput {
    
    @NotNull(message = "newRoute is required")
    @Valid
    public Route newRoute;
    
    
    public UpdateRouteSeatsOutput() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public UpdateRouteSeatsOutput(Route newRoute) {
        this.newRoute = newRoute;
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
        if (newRoute != null) {
            ret = 31 * ret + newRoute.hashCode();
        }
        return ret;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateRouteSeatsOutput)) {
            return false;
        }
        UpdateRouteSeatsOutput other = (UpdateRouteSeatsOutput) obj;
        if ((newRoute == null) != (other.newRoute == null)) {
            return false;
        }
        if ((newRoute != null) && !newRoute.equals(other.newRoute)) {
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
    	UpdateRouteSeatsOutputStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
}
