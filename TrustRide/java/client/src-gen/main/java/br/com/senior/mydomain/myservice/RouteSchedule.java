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
 * Entidade que representa o cronograma de uma rota
 */
@EntityDescription
public class RouteSchedule extends CustomDTO {
    
    public static class Id {
    	
        public String id;
        
        public Id() {
        }
        
        public Id(String routeScheduleId) {
            this.id = routeScheduleId;
        }
        
        public String getRouteScheduleId() {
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
    	
        public List<RouteSchedule> contents;
        
        public PagedResults() {
        }
        
        public PagedResults(List<RouteSchedule> contents) {
            this.contents = contents;
        }
        
        public PagedResults(List<RouteSchedule> contents, Long totalPages, Long totalElements) {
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
     * ID único do cronograma
     */
    public String id;
    
    /**
     * Rota associada ao cronograma
     */
    @ValidEntity(message = "route.id is required")
    public Route route;
    
    /**
     * Dia da semana para a rota
     */
    @NotNull(message = "dayOfWeek is required")
    public DayOfWeek dayOfWeek;
    
    /**
     * Horário de partida
     */
    @NotNull(message = "departureTime is required")
    public java.time.LocalTime departureTime;
    
    /**
     * Reservas para a rota
     */
    @Valid
    public java.util.List<Reservation> reservations;
    
    
	private List<JsonPatch> jsonPatches;
	
    public RouteSchedule() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public RouteSchedule(String id, Route route, DayOfWeek dayOfWeek, java.time.LocalTime departureTime, java.util.List<Reservation> reservations, List<JsonPatch> jsonPatches) {
        this.id = id;
        this.route = route;
        this.dayOfWeek = dayOfWeek;
        this.departureTime = departureTime;
        this.reservations = reservations;
        this.jsonPatches = jsonPatches;
    }
    /** 
     * This convenience constructor allows initialization of all required fields.
     */
    public RouteSchedule(DayOfWeek dayOfWeek, java.time.LocalTime departureTime) {
        this.dayOfWeek = dayOfWeek;
        this.departureTime = departureTime;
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
        if (!(obj instanceof RouteSchedule)) {
            return false;
        }
        RouteSchedule other = (RouteSchedule) obj;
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
    	RouteScheduleStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
	
    public List<JsonPatch> getJsonPatches(){
    	return jsonPatches == null ? java.util.Collections.emptyList() : jsonPatches;
    }
}
