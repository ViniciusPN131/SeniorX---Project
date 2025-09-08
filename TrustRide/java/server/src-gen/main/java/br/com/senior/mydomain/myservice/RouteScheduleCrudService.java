/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;
import br.com.senior.mydomain.myservice.RouteSchedule.Id;
import br.com.senior.messaging.customspringdata.EntityInfo;
import br.com.senior.springbatchintegration.importer.CrudService;
import br.com.senior.messaging.customspringdata.CustomOrder;
import java.util.Set;
import br.com.senior.messaging.customspringdata.Join;
import org.springframework.data.domain.Page;

public interface RouteScheduleCrudService extends CrudService<RouteScheduleEntity> {
	
	public RouteScheduleEntity createRouteSchedule(RouteScheduleEntity toCreate);
	
	@Deprecated
	public RouteScheduleEntity createMergeRouteSchedule(RouteScheduleEntity toCreateMerge);
	
	public RouteScheduleEntity updateRouteSchedule(RouteScheduleEntity toUpdate);
	
	@Deprecated
	public RouteScheduleEntity updateMergeRouteSchedule(RouteScheduleEntity toUpdateMerge);
	
	public void deleteRouteSchedule(Id id);
	
	public void deleteRouteScheduleByRoute(RouteEntity route);
	
	public RouteScheduleEntity retrieveRouteSchedule(Id id);
	
	@Deprecated
	public List<RouteScheduleEntity> listRouteSchedule(int skip, int top);
	
	public Page<RouteScheduleEntity> listRouteSchedulePageable(int skip, int top);
	
	public Page<RouteScheduleEntity> listRouteSchedulePageable(int skip, int top, String orderBy);
	
	public Page<RouteScheduleEntity> listRouteSchedulePageable(int skip, int top, String orderBy, String filter);
	
	public Page<RouteScheduleEntity> listRouteSchedulePageable(int skip, int top, String orderBy, String filter, EntityInfo parentEntity);
	
	public Page<RouteScheduleEntity> listRouteSchedulePageable(int skip, int top, String orderBy, String filter, String parentId);
	
	public void createBulkRouteSchedule(List<RouteScheduleEntity> entities);

	public RouteScheduleBaseRepository getRepository();
	
	public void validateFilterColumns(Set<String> columns, List<Join> joinFields, String lastPath);
	
	public void validateCustomOrders(List<CustomOrder> customOrders);
	
}
