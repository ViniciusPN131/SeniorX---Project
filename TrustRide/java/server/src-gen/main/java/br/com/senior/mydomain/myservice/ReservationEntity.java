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
import javax.persistence.Transient;
import org.springframework.data.domain.Persistable;

@Entity(name="my_domain.my_service.ReservationEntity")
@ODataEntity(id = "reservation")
@Table(name="reservation")
public class ReservationEntity extends CustomEntity implements Persistable<java.util.UUID> {
	
	public static final String SECURITY_RESOURCE = "res://senior.com.br/my_domain/my_service/entities/reservation";

	/**
	 * ID único da reserva
	 */
	@Id
	@GeneratedValue(generator = "uuid2")
	@GenericGenerator(name = "uuid2", strategy = "uuid2")
	@Column(name = "id", updatable = false)
	private java.util.UUID id;
	
	/**
	 * Rota para a qual a reserva foi feita
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "route_schedule")
	private RouteScheduleEntity routeSchedule;
	
	/**
	 * Passageiro que fez a reserva
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "passenger")
	private AppUserEntity passenger;
	
	/**
	 * Status atual da reserva
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "status")
	private ReservationStatus status;
	
	/**
	 * Endereços de parada da rota
	 */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "pickup_point")
	private AddressEntity pickupPoint;
	
	@Transient
	private boolean _newEntity;
	
	@Override
	public java.util.UUID getPk() {
		return this.id;
	}
	
	@Override
	public String getServiceEntityName() {
		return "reservation";
	}
	
	public java.util.UUID getId() {
		return id;
	}
	
	public RouteScheduleEntity getRouteSchedule() {
		return routeSchedule;
	}
	
	public AppUserEntity getPassenger() {
		return passenger;
	}
	
	public ReservationStatus getStatus() {
		return status;
	}
	
	public AddressEntity getPickupPoint() {
		return pickupPoint;
	}
	
	public void setId(java.util.UUID id) {
		this.id = id;
	}
	
	/**
	 * Internal use only.
	 */
	void setRouteSchedule(RouteScheduleEntity routeSchedule) {
		this.routeSchedule = routeSchedule;
	}
	
	public void setPassenger(AppUserEntity passenger) {
		this.passenger = passenger;
	}
	
	public void setStatus(ReservationStatus status) {
		this.status = status;
	}
	
	public void setPickupPoint(AddressEntity pickupPoint) {
		this.pickupPoint = pickupPoint;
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
	    if (!(obj instanceof ReservationEntity)) {
	        return false;
	    }
	    ReservationEntity other = (ReservationEntity) obj;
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
		ReservationEntityStringSerializer.INSTANCE.serialize(this, sb, appended);
	}
	
}
