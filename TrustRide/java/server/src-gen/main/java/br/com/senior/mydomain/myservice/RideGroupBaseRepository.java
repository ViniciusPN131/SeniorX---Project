/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import org.springframework.data.jpa.repository.Query;
import br.com.senior.messaging.customspringdata.CustomRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface RideGroupBaseRepository extends CustomRepository<RideGroupEntity, java.util.UUID> {
	
	@Query("select d from my_domain.my_service.RideGroupEntity p left join p.routes d where p.id = ?1 and d.id = ?2")
	RouteEntity findRoutesByRideGroupIdAndRouteId(java.util.UUID RideGroupId, java.util.UUID RouteId);
	
}
