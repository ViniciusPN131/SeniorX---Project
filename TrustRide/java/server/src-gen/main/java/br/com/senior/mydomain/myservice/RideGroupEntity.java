/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.GeneratedValue;
import org.hibernate.annotations.GenericGenerator;

import br.com.senior.custom.CustomEntity;
import br.com.senior.custom.odata.entity.ODataEntity;

import javax.persistence.FetchType;
import javax.persistence.ManyToOne;
import javax.persistence.JoinColumn;
import java.util.Optional;
import javax.persistence.ManyToMany;
import javax.persistence.CascadeType;
import javax.persistence.JoinTable;
import javax.persistence.OneToMany;
import javax.persistence.Transient;
import org.springframework.data.domain.Persistable;

@Entity(name="my_domain.my_service.RideGroupEntity")
@ODataEntity(id = "rideGroup")
@Table(name="ride_group")
public class RideGroupEntity extends CustomEntity implements Persistable<java.util.UUID> {
	
	public static final String SECURITY_RESOURCE = "res://senior.com.br/my_domain/my_service/entities/rideGroup";

	/**
	 * ID único do grupo
	 */
	@Id
	@GeneratedValue(generator = "uuid2")
	@GenericGenerator(name = "uuid2", strategy = "uuid2")
	@Column(name = "id", updatable = false)
	private java.util.UUID id;
	
	/**
	 * Nome do grupo
	 */
	@Column(name = "name")
	private String name;
	
	/**
	 * Endereço de destino do grupo
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "destination")
	private AddressEntity destination;
	
	/**
	 * Usuários membros do grupo
	 */
	@ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST})
	@JoinTable(name = "ride_group_app_users",
	          joinColumns = @JoinColumn(name = "ride_group_id", referencedColumnName = "id"),
	          inverseJoinColumns = @JoinColumn(name = "app_users_id", referencedColumnName = "id"))
	private java.util.Set<AppUserEntity> appUsers = new java.util.LinkedHashSet<>();
	
	/**
	 * Administrador/criador do grupo
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "admin")
	private AppUserEntity admin;
	
	/**
	 * Rotas do grupo
	 */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "rideGroup", cascade = CascadeType.ALL, orphanRemoval = true)
	private java.util.List<RouteEntity> routes = new ArrayList<>();
	
	@Transient
	private boolean _newEntity;
	
	@Override
	public java.util.UUID getPk() {
		return this.id;
	}
	
	@Override
	public String getServiceEntityName() {
		return "rideGroup";
	}
	
	public java.util.UUID getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public AddressEntity getDestination() {
		return destination;
	}
	
	public java.util.Set<AppUserEntity> getAppUsers() {
		return appUsers;
	}
	
	public AppUserEntity getAdmin() {
		return admin;
	}
	
	public java.util.List<RouteEntity> getRoutes() {
		return routes;
	}
	
	public void setId(java.util.UUID id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setDestination(AddressEntity destination) {
		this.destination = destination;
	}
	
	public void forceSetAppUsers(List<AppUserEntity> appUsers){
		this.appUsers = new java.util.HashSet<>(appUsers);
	}
	
	public void setAppUsers(List<AppUserEntity> appUsers) {
		if (appUsers != null) {
			appUsers.forEach(this::addToAppUsers);
		} else {
			final java.util.Set<AppUserEntity> current = new java.util.LinkedHashSet<AppUserEntity>();
			current.addAll(this.appUsers);
			current.forEach(this::removeFromAppUsers);
		}
	}
	
	public void addToAppUsers(AppUserEntity appUserEntity) {
		if (appUserEntity.getId() == null || !appUsers.contains(appUserEntity)) {
			appUsers.add(appUserEntity);
			appUserEntity.getRideGroups().add(this);
		}
	}
	
	public AppUserEntity getFromAppUsers(java.util.UUID appUserEntityId) {
		Optional<AppUserEntity> entity = appUsers.stream().filter(e -> e.getId().equals(appUserEntityId)).findFirst();
		if (entity.isPresent()) {
			return entity.get();
		}
		return null;
	}
	
	public void removeFromAppUsers(AppUserEntity appUserEntity) {
		appUsers.remove(appUserEntity);
		appUserEntity.getRideGroups().remove(this);
	}
	
	public void setAdmin(AppUserEntity admin) {
		this.admin = admin;
	}
	
	public void setRoutes(List<RouteEntity> routes) {
		if (routes != null) {
			routes.forEach(this::addToRoutes);
		} else {
			final List<RouteEntity> current = new ArrayList<RouteEntity>();
			current.addAll(this.routes);
			current.forEach(this::removeFromRoutes);
		}
	}
	
	public void addToRoutes(RouteEntity routeEntity) {
		if (routeEntity.getId() == null || !routes.contains(routeEntity)) {
			routes.add(routeEntity);
			routeEntity.setRideGroup(this);
		} else {
			//required for merge operations
			routes.remove(routes.indexOf(routeEntity));
			routes.add(routeEntity);
			routeEntity.setRideGroup(this);
		}
	}
	
	public RouteEntity getFromRoutes(java.util.UUID routeEntityId) {
		Optional<RouteEntity> entity = routes.stream().filter(e -> e.getId().equals(routeEntityId)).findFirst();
		if (entity.isPresent()) {
			return entity.get();
		}
		return null;
	}
	
	public void removeFromRoutes(RouteEntity routeEntity) {
		routes.remove(routeEntity);
		routeEntity.setRideGroup(null);
	}
	
	@Override
	public boolean isNew() {
		return _newEntity;
	}
	
	public void defineAsNewEntity() {
		this._newEntity = true;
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
	    if (!(obj instanceof RideGroupEntity)) {
	        return false;
	    }
	    RideGroupEntity other = (RideGroupEntity) obj;
	    if (id == null) {
	        return false;
	    }
	    if ((id != null) && !id.equals(other.id)) {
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
	
	void toString(StringBuilder sb, List<Object> appended) {
		RideGroupEntityStringSerializer.INSTANCE.serialize(this, sb, appended);
	}
	
}
