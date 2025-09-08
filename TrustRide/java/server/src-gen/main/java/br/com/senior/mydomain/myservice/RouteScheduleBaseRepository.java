/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import br.com.senior.messaging.customspringdata.CustomRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface RouteScheduleBaseRepository extends CustomRepository<RouteScheduleEntity, java.util.UUID> {
	
	List<RouteScheduleEntity> findByRoute(RouteEntity route);
	
	void deleteByRoute(RouteEntity route);
	
	@Query("select d from my_domain.my_service.RouteScheduleEntity p left join p.reservations d where p.id = ?1 and d.id = ?2")
	ReservationEntity findReservationsByRouteScheduleIdAndReservationId(java.util.UUID RouteScheduleId, java.util.UUID ReservationId);
	
}
