package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.validation.constraints.NotNull;

import br.com.senior.messaging.model.EntityDescription;
import br.com.senior.messaging.model.EntityId;
import br.com.senior.custom.CustomDTO;

/**
 * Entidade que representa uma reserva
 */
@EntityDescription
public class Reservation extends CustomDTO {
    
    public static class Id {
    	
        public String id;
        
        public Id() {
        }
        
        public Id(String reservationId) {
            this.id = reservationId;
        }
        
        public String getReservationId() {
            return id;
        }
        
        public String getId() {
            return id;
        }
        
    	public void normalize(Map<String, Object> headers) {
    		MyServiceNormalizer.normalize(this, headers);
    	}
    	
    }
    
    public static class PagedResults {
    	public Long totalPages;
    	public Long totalElements;
    	
        public List<Reservation> contents;
        
        public PagedResults() {
        }
        
        public PagedResults(List<Reservation> contents) {
            this.contents = contents;
        }
        
        public PagedResults(List<Reservation> contents, Long totalPages, Long totalElements) {
            this.contents = contents;
            this.totalPages = totalPages;
            this.totalElements = totalElements;
        }
    }
    
    public static class PageRequest {
        public Long offset;
        public Long size;
        public boolean translations;
        public String orderBy;
        public String filter;
        public List<String> displayFields;
        
        public PageRequest() {
        }
        
        public PageRequest(Long offset, Long size) {
            this(offset, size, null, null);
        }
        
        public PageRequest(Long offset, Long size, String orderBy) {
            this(offset, size, orderBy, null);
        }
        
        public PageRequest(Long offset, Long size, String orderBy, String filter) {
            this(offset, size, orderBy, filter, null);
       	}
        
        public PageRequest(Long offset, Long size, String orderBy, String filter, List<String> displayFields) {
            this.offset = offset;
        	this.size = size;
        	this.orderBy = orderBy;
        	this.filter = filter;
        	this.displayFields = displayFields;
        }
    }
    			    
    public static class GetRequest {
        public String id;
        public List<String> displayFields;
        public boolean translations;
        
        public GetRequest() {
        }
        
        public GetRequest(String id) {
            this(id, null);
        }
        
        public GetRequest(String id, List<String> displayFields) {
            this.id = id;
            this.displayFields = displayFields;
        }
    }

    @EntityId
    /**
     * ID único da reserva
     */
    public String id;
    
    /**
     * Rota para a qual a reserva foi feita
     */
    @ValidEntity(message = "routeSchedule.id is required")
    public RouteSchedule routeSchedule;
    
    /**
     * Passageiro que fez a reserva
     */
    @NotNull(message = "passenger is required")
    @ValidEntity(message = "passenger.id is required")
    public AppUser passenger;
    
    /**
     * Status atual da reserva
     */
    public ReservationStatus status;
    
    /**
     * Endereços de parada da rota
     */
    @NotNull(message = "pickupPoint is required")
    @ValidEntity(message = "pickupPoint.id is required")
    public Address pickupPoint;
    
    
	private List<JsonPatch> jsonPatches;
	
    public Reservation() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public Reservation(String id, RouteSchedule routeSchedule, AppUser passenger, ReservationStatus status, Address pickupPoint, List<JsonPatch> jsonPatches) {
        this.id = id;
        this.routeSchedule = routeSchedule;
        this.passenger = passenger;
        this.status = status;
        this.pickupPoint = pickupPoint;
        this.jsonPatches = jsonPatches;
    }
    /** 
     * This convenience constructor allows initialization of all required fields.
     */
    public Reservation(AppUser passenger, Address pickupPoint) {
        this.passenger = passenger;
        this.pickupPoint = pickupPoint;
    }
    
    public void normalize(Map<String, Object> headers) {
    	MyServiceNormalizer.normalize(this, headers);
    }
    
    public void validate() {
    	validate(true);
    }
    
    public void validate(boolean required) {
    	validate(null, true);
    }
    
    public void validate(Map<String, Object> headers, boolean required) {
    	validate(headers, required, new ArrayList<>());
    }
    
    void validate(Map<String, Object> headers, boolean required, List<Object> validated) {
    	MyServiceValidator.validate(this, headers, required, validated);
    }
    @Override
    public int hashCode() {
        int ret = 1;
        if (id != null) {
            ret = 31 * ret + id.hashCode();
        }
        return ret;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Reservation)) {
            return false;
        }
        Reservation other = (Reservation) obj;
        if (id == null || !id.equals(other.id)) {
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
    	ReservationStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
	
    public List<JsonPatch> getJsonPatches(){
    	return jsonPatches == null ? java.util.Collections.emptyList() : jsonPatches;
    }
}
