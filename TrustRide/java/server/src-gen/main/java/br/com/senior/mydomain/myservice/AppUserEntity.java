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
import java.util.Optional;
import javax.persistence.ManyToMany;
import javax.persistence.CascadeType;
import javax.persistence.OneToMany;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.Transient;
import org.springframework.data.domain.Persistable;

@Entity(name="my_domain.my_service.AppUserEntity")
@ODataEntity(id = "appUser")
@Table(name="app_user")
public class AppUserEntity extends CustomEntity implements Persistable<java.util.UUID> {
	
	public static final String SECURITY_RESOURCE = "res://senior.com.br/my_domain/my_service/entities/appUser";

	/**
	 * ID único do usuário
	 */
	@Id
	@GeneratedValue(generator = "uuid2")
	@GenericGenerator(name = "uuid2", strategy = "uuid2")
	@Column(name = "id", updatable = false)
	private java.util.UUID id;
	
	/**
	 * Nome completo do usuário
	 */
	@Column(name = "name")
	private String name;
	
	/**
	 * Endereço de email do usuário
	 */
	@Column(name = "email", length = 254)
	private String email;
	
	/**
	 * Senha do usuário (criptografada)
	 */
	@Column(name = "password")
	private String password;
	
	/**
	 * Grupos aos quais o usuário pertence
	 */
	@ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST}, mappedBy = "appUsers")
	private java.util.Set<RideGroupEntity> rideGroups = new java.util.HashSet<>();
	
	/**
	 * Documentos de validação do usuário
	 */
	@OneToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "app_user_documents",
	          joinColumns = @JoinColumn(name = "app_user_id", referencedColumnName = "id"),
	          inverseJoinColumns = @JoinColumn(name = "documents_id", referencedColumnName = "id"))
	private java.util.List<ValidationEntity> documents = new ArrayList<>();
	
	/**
	 * Rotas em que o usuário é motorista
	 */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "driver")
	private java.util.List<RouteEntity> routes = new ArrayList<>();
	
	/**
	 * Reservas feitas pelo usuário
	 */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "passenger")
	private java.util.List<ReservationEntity> reservations = new ArrayList<>();
	
	@Transient
	private boolean _newEntity;
	
	@Override
	public java.util.UUID getPk() {
		return this.id;
	}
	
	@Override
	public String getServiceEntityName() {
		return "appUser";
	}
	
	public java.util.UUID getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getEmail() {
		return email;
	}
	
	public String getPassword() {
		return password;
	}
	
	public java.util.Set<RideGroupEntity> getRideGroups() {
		return rideGroups;
	}
	
	public java.util.List<ValidationEntity> getDocuments() {
		return documents;
	}
	
	public java.util.List<RouteEntity> getRoutes() {
		return routes;
	}
	
	public java.util.List<ReservationEntity> getReservations() {
		return reservations;
	}
	
	public void setId(java.util.UUID id) {
		this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public void forceSetRideGroups(List<RideGroupEntity> rideGroups){
		this.rideGroups = new java.util.HashSet<>(rideGroups);
	}
	
	public void setRideGroups(List<RideGroupEntity> rideGroups) {
		if (rideGroups != null) {
			rideGroups.forEach(this::addToRideGroups);
		} else {
			final java.util.Set<RideGroupEntity> current = new java.util.LinkedHashSet<RideGroupEntity>();
			current.addAll(this.rideGroups);
			current.forEach(this::removeFromRideGroups);
		}
	}
	
	public void addToRideGroups(RideGroupEntity rideGroupEntity) {
		rideGroupEntity.addToAppUsers(this);
	}
	
	public RideGroupEntity getFromRideGroups(java.util.UUID rideGroupEntityId) {
		Optional<RideGroupEntity> entity = rideGroups.stream().filter(e -> e.getId().equals(rideGroupEntityId)).findFirst();
		if (entity.isPresent()) {
			return entity.get();
		}
		return null;
	}
	
	public void removeFromRideGroups(RideGroupEntity rideGroupEntity) {
		rideGroupEntity.removeFromAppUsers(this);
	}
	
	public void setDocuments(List<ValidationEntity> documents) {
		this.documents.clear();
		if (documents != null) {
			documents.forEach(this::addToDocuments);
		}
	}
	
	public void addToDocuments(ValidationEntity validationEntity) {
		if (validationEntity.getId() == null || !documents.contains(validationEntity)) {
			documents.add(validationEntity);
		}
	}
	
	public void removeFromDocuments(ValidationEntity validationEntity) {
		documents.remove(validationEntity);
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
			routeEntity.setDriver(this);
		} else {
			//required for merge operations
			routes.remove(routes.indexOf(routeEntity));
			routes.add(routeEntity);
			routeEntity.setDriver(this);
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
		routeEntity.setDriver(null);
	}
	
	public void setReservations(List<ReservationEntity> reservations) {
		if (reservations != null) {
			reservations.forEach(this::addToReservations);
		} else {
			final List<ReservationEntity> current = new ArrayList<ReservationEntity>();
			current.addAll(this.reservations);
			current.forEach(this::removeFromReservations);
		}
	}
	
	public void addToReservations(ReservationEntity reservationEntity) {
		if (reservationEntity.getId() == null || !reservations.contains(reservationEntity)) {
			reservations.add(reservationEntity);
			reservationEntity.setPassenger(this);
		} else {
			//required for merge operations
			reservations.remove(reservations.indexOf(reservationEntity));
			reservations.add(reservationEntity);
			reservationEntity.setPassenger(this);
		}
	}
	
	public ReservationEntity getFromReservations(java.util.UUID reservationEntityId) {
		Optional<ReservationEntity> entity = reservations.stream().filter(e -> e.getId().equals(reservationEntityId)).findFirst();
		if (entity.isPresent()) {
			return entity.get();
		}
		return null;
	}
	
	public void removeFromReservations(ReservationEntity reservationEntity) {
		reservations.remove(reservationEntity);
		reservationEntity.setPassenger(null);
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
	    if (!(obj instanceof AppUserEntity)) {
	        return false;
	    }
	    AppUserEntity other = (AppUserEntity) obj;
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
		AppUserEntityStringSerializer.INSTANCE.serialize(this, sb, appended);
	}
	
}
