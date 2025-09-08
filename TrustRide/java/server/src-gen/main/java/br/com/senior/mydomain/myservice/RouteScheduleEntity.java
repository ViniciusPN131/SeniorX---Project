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

@Entity(name="my_domain.my_service.RouteScheduleEntity")
@ODataEntity(id = "routeSchedule")
@Table(name="route_schedule")
public class RouteScheduleEntity extends CustomEntity implements Persistable<java.util.UUID> {
	
	public static final String SECURITY_RESOURCE = "res://senior.com.br/my_domain/my_service/entities/routeSchedule";

	/**
	 * ID único do cronograma
	 */
	@Id
	@GeneratedValue(generator = "uuid2")
	@GenericGenerator(name = "uuid2", strategy = "uuid2")
	@Column(name = "id", updatable = false)
	private java.util.UUID id;
	
	/**
	 * Rota associada ao cronograma
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "route")
	private RouteEntity route;
	
	/**
	 * Dia da semana para a rota
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "day_of_week")
	private DayOfWeek dayOfWeek;
	
	/**
	 * Horário de partida
	 */
	@Column(name = "departure_time")
	private java.time.LocalTime departureTime;
	
	/**
	 * Reservas para a rota
	 */
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "routeSchedule", cascade = CascadeType.ALL, orphanRemoval = true)
	private java.util.List<ReservationEntity> reservations = new ArrayList<>();
	
	@Transient
	private boolean _newEntity;
	
	@Override
	public java.util.UUID getPk() {
		return this.id;
	}
	
	@Override
	public String getServiceEntityName() {
		return "routeSchedule";
	}
	
	public java.util.UUID getId() {
		return id;
	}
	
	public RouteEntity getRoute() {
		return route;
	}
	
	public DayOfWeek getDayOfWeek() {
		return dayOfWeek;
	}
	
	public java.time.LocalTime getDepartureTime() {
		return departureTime;
	}
	
	public java.util.List<ReservationEntity> getReservations() {
		return reservations;
	}
	
	public void setId(java.util.UUID id) {
		this.id = id;
	}
	
	/**
	 * Internal use only.
	 */
	void setRoute(RouteEntity route) {
		this.route = route;
	}
	
	public void setDayOfWeek(DayOfWeek dayOfWeek) {
		this.dayOfWeek = dayOfWeek;
	}
	
	public void setDepartureTime(java.time.LocalTime departureTime) {
		this.departureTime = departureTime;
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
			reservationEntity.setRouteSchedule(this);
		} else {
			//required for merge operations
			reservations.remove(reservations.indexOf(reservationEntity));
			reservations.add(reservationEntity);
			reservationEntity.setRouteSchedule(this);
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
		reservationEntity.setRouteSchedule(null);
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
	    if (!(obj instanceof RouteScheduleEntity)) {
	        return false;
	    }
	    RouteScheduleEntity other = (RouteScheduleEntity) obj;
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
		RouteScheduleEntityStringSerializer.INSTANCE.serialize(this, sb, appended);
	}
	
}
