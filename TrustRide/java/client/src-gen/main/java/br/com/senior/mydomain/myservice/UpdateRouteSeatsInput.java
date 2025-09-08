package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.validation.constraints.NotNull;


public class UpdateRouteSeatsInput {
    
    @NotNull(message = "routeId is required")
    public String routeId;
    
    @NotNull(message = "newTotalSeats is required")
    public Long newTotalSeats;
    
    
    public UpdateRouteSeatsInput() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public UpdateRouteSeatsInput(String routeId, Long newTotalSeats) {
        this.routeId = routeId;
        this.newTotalSeats = newTotalSeats;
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
        if (routeId != null) {
            ret = 31 * ret + routeId.hashCode();
        }
        if (newTotalSeats != null) {
            ret = 31 * ret + newTotalSeats.hashCode();
        }
        return ret;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateRouteSeatsInput)) {
            return false;
        }
        UpdateRouteSeatsInput other = (UpdateRouteSeatsInput) obj;
        if ((routeId == null) != (other.routeId == null)) {
            return false;
        }
        if ((routeId != null) && !routeId.equals(other.routeId)) {
            return false;
        }
        if ((newTotalSeats == null) != (other.newTotalSeats == null)) {
            return false;
        }
        if ((newTotalSeats != null) && !newTotalSeats.equals(other.newTotalSeats)) {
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
    	UpdateRouteSeatsInputStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
}
