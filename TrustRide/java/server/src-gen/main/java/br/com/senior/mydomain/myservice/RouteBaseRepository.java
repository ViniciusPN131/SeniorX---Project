/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import org.springframework.data.jpa.repository.Query;
import br.com.senior.messaging.customspringdata.CustomRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface RouteBaseRepository extends CustomRepository<RouteEntity, java.util.UUID> {
	
	@Query("select d from my_domain.my_service.RouteEntity p left join p.routeSchedules d where p.id = ?1 and d.id = ?2")
	RouteScheduleEntity findRouteSchedulesByRouteIdAndRouteScheduleId(java.util.UUID RouteId, java.util.UUID RouteScheduleId);
	
}
