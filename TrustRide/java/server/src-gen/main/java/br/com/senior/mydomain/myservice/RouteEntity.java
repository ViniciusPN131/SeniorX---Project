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
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import org.hibernate.annotations.GenericGenerator;

import br.com.senior.custom.CustomEntity;
import br.com.senior.custom.odata.entity.ODataEntity;

import javax.persistence.FetchType;
import javax.persistence.ManyToOne;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.CascadeType;
import java.util.Optional;
import javax.persistence.Transient;
import org.springframework.data.domain.Persistable;

@Entity(name="my_domain.my_service.RouteEntity")
@ODataEntity(id = "route")
@Table(name="route")
public class RouteEntity extends CustomEntity implements Persistable<java.util.UUID> {
	
	public static final String SECURITY_RESOURCE = "res://senior.com.br/my_domain/my_service/entities/route";

	/**
	 * ID único da rota
	 */
	@Id
	@GeneratedValue(generator = "uuid2")
	@GenericGenerator(name = "uuid2", strategy = "uuid2")
	@Column(name = "id", updatable = false)
	private java.util.UUID id;
	
	/**
	 * Grupo associado à rota
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ride_group")
	private RideGroupEntity rideGroup;
	
	/**
	 * Motorista responsável pela rota
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "driver")
	private AppUserEntity driver;
	
	/**
	 * Endereço de origem da rota
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "origin")
	private AddressEntity origin;
	
	/**
	 * Direção da rota
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "direction")
	private Direction direction;
	
	/**
	 * Total de assentos disponíveis
	 */
	@Column(name = "total_seats")
	private Long totalSeats;
	
	/**
	 * Cronogramas da rota
	 */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "route", cascade = CascadeType.ALL, orphanRemoval = true)
	private java.util.List<RouteScheduleEntity> routeSchedules = new ArrayList<>();
	
	/**
	 * Data de criação da rota
	 */
	@Column(name = "created_at")
	private java.time.Instant createdAt;
	
	@Transient
	private boolean _newEntity;
	
	@Override
	public java.util.UUID getPk() {
		return this.id;
	}
	
	@Override
	public String getServiceEntityName() {
		return "route";
	}
	
	public java.util.UUID getId() {
		return id;
	}
	
	public RideGroupEntity getRideGroup() {
		return rideGroup;
	}
	
	public AppUserEntity getDriver() {
		return driver;
	}
	
	public AddressEntity getOrigin() {
		return origin;
	}
	
	public Direction getDirection() {
		return direction;
	}
	
	public Long getTotalSeats() {
		return totalSeats;
	}
	
	public java.util.List<RouteScheduleEntity> getRouteSchedules() {
		return routeSchedules;
	}
	
	public java.time.Instant getCreatedAt() {
		return createdAt;
	}
	
	public void setId(java.util.UUID id) {
		this.id = id;
	}
	
	public void setRideGroup(RideGroupEntity rideGroup) {
		this.rideGroup = rideGroup;
	}
	
	public void setDriver(AppUserEntity driver) {
		this.driver = driver;
	}
	
	public void setOrigin(AddressEntity origin) {
		this.origin = origin;
	}
	
	public void setDirection(Direction direction) {
		this.direction = direction;
	}
	
	public void setTotalSeats(Long totalSeats) {
		this.totalSeats = totalSeats;
	}
	
	public void setRouteSchedules(List<RouteScheduleEntity> routeSchedules) {
		if (routeSchedules != null) {
			routeSchedules.forEach(this::addToRouteSchedules);
		} else {
			final List<RouteScheduleEntity> current = new ArrayList<RouteScheduleEntity>();
			current.addAll(this.routeSchedules);
			current.forEach(this::removeFromRouteSchedules);
		}
	}
	
	public void addToRouteSchedules(RouteScheduleEntity routeScheduleEntity) {
		if (routeScheduleEntity.getId() == null || !routeSchedules.contains(routeScheduleEntity)) {
			routeSchedules.add(routeScheduleEntity);
			routeScheduleEntity.setRoute(this);
		} else {
			//required for merge operations
			routeSchedules.remove(routeSchedules.indexOf(routeScheduleEntity));
			routeSchedules.add(routeScheduleEntity);
			routeScheduleEntity.setRoute(this);
		}
	}
	
	public RouteScheduleEntity getFromRouteSchedules(java.util.UUID routeScheduleEntityId) {
		Optional<RouteScheduleEntity> entity = routeSchedules.stream().filter(e -> e.getId().equals(routeScheduleEntityId)).findFirst();
		if (entity.isPresent()) {
			return entity.get();
		}
		return null;
	}
	
	public void removeFromRouteSchedules(RouteScheduleEntity routeScheduleEntity) {
		routeSchedules.remove(routeScheduleEntity);
		routeScheduleEntity.setRoute(null);
	}
	
	public void setCreatedAt(java.time.Instant createdAt) {
		this.createdAt = createdAt;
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
	    if (!(obj instanceof RouteEntity)) {
	        return false;
	    }
	    RouteEntity other = (RouteEntity) obj;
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
		RouteEntityStringSerializer.INSTANCE.serialize(this, sb, appended);
	}
	
}
