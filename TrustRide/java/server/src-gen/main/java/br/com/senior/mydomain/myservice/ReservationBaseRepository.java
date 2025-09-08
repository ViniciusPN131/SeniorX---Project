/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;

import br.com.senior.messaging.customspringdata.CustomRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface ReservationBaseRepository extends CustomRepository<ReservationEntity, java.util.UUID> {
	
	List<ReservationEntity> findByRouteSchedule(RouteScheduleEntity routeSchedule);
	
	void deleteByRouteSchedule(RouteScheduleEntity routeSchedule);
	
}
