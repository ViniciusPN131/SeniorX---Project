/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;
import br.com.senior.mydomain.myservice.Route.Id;
import br.com.senior.messaging.customspringdata.EntityInfo;
import br.com.senior.springbatchintegration.importer.CrudService;
import br.com.senior.messaging.customspringdata.CustomOrder;
import java.util.Set;
import br.com.senior.messaging.customspringdata.Join;
import org.springframework.data.domain.Page;

public interface RouteCrudService extends CrudService<RouteEntity> {
	
	public RouteEntity createRoute(RouteEntity toCreate);
	
	@Deprecated
	public RouteEntity createMergeRoute(RouteEntity toCreateMerge);
	
	public RouteEntity updateRoute(RouteEntity toUpdate);
	
	@Deprecated
	public RouteEntity updateMergeRoute(RouteEntity toUpdateMerge);
	
	public void deleteRoute(Id id);
	
	public RouteEntity retrieveRoute(Id id);
	
	@Deprecated
	public List<RouteEntity> listRoute(int skip, int top);
	
	public Page<RouteEntity> listRoutePageable(int skip, int top);
	
	public Page<RouteEntity> listRoutePageable(int skip, int top, String orderBy);
	
	public Page<RouteEntity> listRoutePageable(int skip, int top, String orderBy, String filter);
	
	public Page<RouteEntity> listRoutePageable(int skip, int top, String orderBy, String filter, EntityInfo parentEntity);
	
	public void createBulkRoute(List<RouteEntity> entities);

	public RouteBaseRepository getRepository();
	
	public void validateFilterColumns(Set<String> columns, List<Join> joinFields, String lastPath);
	
	public void validateCustomOrders(List<CustomOrder> customOrders);
	
}
