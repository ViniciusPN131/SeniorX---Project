package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.validation.constraints.NotNull;
import javax.validation.Valid;

import br.com.senior.messaging.model.EntityDescription;
import br.com.senior.messaging.model.EntityId;
import br.com.senior.custom.CustomDTO;

/**
 * Entidade que representa uma rota
 */
@EntityDescription
public class Route extends CustomDTO {
    
    public static class Id {
    	
        public String id;
        
        public Id() {
        }
        
        public Id(String routeId) {
            this.id = routeId;
        }
        
        public String getRouteId() {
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
    	
        public List<Route> contents;
        
        public PagedResults() {
        }
        
        public PagedResults(List<Route> contents) {
            this.contents = contents;
        }
        
        public PagedResults(List<Route> contents, Long totalPages, Long totalElements) {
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
     * ID único da rota
     */
    public String id;
    
    /**
     * Grupo associado à rota
     */
    @ValidEntity(message = "rideGroup.id is required")
    public RideGroup rideGroup;
    
    /**
     * Motorista responsável pela rota
     */
    @ValidEntity(message = "driver.id is required")
    public AppUser driver;
    
    /**
     * Endereço de origem da rota
     */
    @ValidEntity(message = "origin.id is required")
    public Address origin;
    
    /**
     * Direção da rota
     */
    @NotNull(message = "direction is required")
    public Direction direction;
    
    /**
     * Total de assentos disponíveis
     */
    @NotNull(message = "totalSeats is required")
    public Long totalSeats;
    
    /**
     * Cronogramas da rota
     */
    @Valid
    public java.util.List<RouteSchedule> routeSchedules;
    
    /**
     * Data de criação da rota
     */
    public java.time.Instant createdAt;
    
    
	private List<JsonPatch> jsonPatches;
	
    public Route() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public Route(String id, RideGroup rideGroup, AppUser driver, Address origin, Direction direction, Long totalSeats, java.util.List<RouteSchedule> routeSchedules, java.time.Instant createdAt, List<JsonPatch> jsonPatches) {
        this.id = id;
        this.rideGroup = rideGroup;
        this.driver = driver;
        this.origin = origin;
        this.direction = direction;
        this.totalSeats = totalSeats;
        this.routeSchedules = routeSchedules;
        this.createdAt = createdAt;
        this.jsonPatches = jsonPatches;
    }
    /** 
     * This convenience constructor allows initialization of all required fields.
     */
    public Route(Direction direction, Long totalSeats) {
        this.direction = direction;
        this.totalSeats = totalSeats;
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
        if (!(obj instanceof Route)) {
            return false;
        }
        Route other = (Route) obj;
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
    	RouteStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
	
    public List<JsonPatch> getJsonPatches(){
    	return jsonPatches == null ? java.util.Collections.emptyList() : jsonPatches;
    }
}
