package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import br.com.senior.messaging.model.EntityDescription;
import br.com.senior.messaging.model.EntityId;
import br.com.senior.custom.CustomDTO;
import br.com.senior.messagecryptoapi.adapter.MessageCryptoAdapter;
import com.google.gson.annotations.JsonAdapter;

/**
 * Entidade que representa um usuário do sistema
 */
@EntityDescription
public class AppUser extends CustomDTO {
    
    public static class Id {
    	
        public String id;
        
        public Id() {
        }
        
        public Id(String appUserId) {
            this.id = appUserId;
        }
        
        public String getAppUserId() {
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
    	
        public List<AppUser> contents;
        
        public PagedResults() {
        }
        
        public PagedResults(List<AppUser> contents) {
            this.contents = contents;
        }
        
        public PagedResults(List<AppUser> contents, Long totalPages, Long totalElements) {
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
     * ID único do usuário
     */
    public String id;
    
    /**
     * Nome completo do usuário
     */
    @NotNull(message = "name is required")
    public String name;
    
    /**
     * Endereço de email do usuário
     */
    @NotNull(message = "email is required")
    @Size(max = 254, message = "email max length is {max}")
    public String email;
    
    /**
     * Senha do usuário (criptografada)
     */
    @JsonAdapter(MessageCryptoAdapter.class)
    @NotNull(message = "password is required")
    public String password;
    
    /**
     * Grupos aos quais o usuário pertence
     */
    @ValidEntity(message = "rideGroups.id is required")
    public java.util.List<RideGroup> rideGroups;
    
    /**
     * Documentos de validação do usuário
     */
    @ValidEntity(message = "documents.id is required")
    public java.util.List<Validation> documents;
    
    /**
     * Rotas em que o usuário é motorista
     */
    @ValidEntity(message = "routes.id is required")
    public java.util.List<Route> routes;
    
    /**
     * Reservas feitas pelo usuário
     */
    @ValidEntity(message = "reservations.id is required")
    public java.util.List<Reservation> reservations;
    
    
	private List<JsonPatch> jsonPatches;
	
    public AppUser() {
    }
    
    /** 
     * This constructor allows initialization of all fields, required and optional.
     */
    public AppUser(String id, String name, String email, String password, java.util.List<RideGroup> rideGroups, java.util.List<Validation> documents, java.util.List<Route> routes, java.util.List<Reservation> reservations, List<JsonPatch> jsonPatches) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.rideGroups = rideGroups;
        this.documents = documents;
        this.routes = routes;
        this.reservations = reservations;
        this.jsonPatches = jsonPatches;
    }
    /** 
     * This convenience constructor allows initialization of all required fields.
     */
    public AppUser(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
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
        if (!(obj instanceof AppUser)) {
            return false;
        }
        AppUser other = (AppUser) obj;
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
    	AppUserStringSerializer.INSTANCE.serialize(this, sb, appended);
    }
    
	
    public List<JsonPatch> getJsonPatches(){
    	return jsonPatches == null ? java.util.Collections.emptyList() : jsonPatches;
    }
}
