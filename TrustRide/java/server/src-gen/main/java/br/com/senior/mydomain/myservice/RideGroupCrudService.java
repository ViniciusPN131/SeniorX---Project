/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;
import br.com.senior.mydomain.myservice.RideGroup.Id;
import br.com.senior.messaging.customspringdata.EntityInfo;
import br.com.senior.springbatchintegration.importer.CrudService;
import br.com.senior.messaging.customspringdata.CustomOrder;
import java.util.Set;
import br.com.senior.messaging.customspringdata.Join;
import org.springframework.data.domain.Page;

public interface RideGroupCrudService extends CrudService<RideGroupEntity> {
	
	public RideGroupEntity createRideGroup(RideGroupEntity toCreate);
	
	@Deprecated
	public RideGroupEntity createMergeRideGroup(RideGroupEntity toCreateMerge);
	
	public RideGroupEntity updateRideGroup(RideGroupEntity toUpdate);
	
	@Deprecated
	public RideGroupEntity updateMergeRideGroup(RideGroupEntity toUpdateMerge);
	
	public void deleteRideGroup(Id id);
	
	public RideGroupEntity retrieveRideGroup(Id id);
	
	@Deprecated
	public List<RideGroupEntity> listRideGroup(int skip, int top);
	
	public Page<RideGroupEntity> listRideGroupPageable(int skip, int top);
	
	public Page<RideGroupEntity> listRideGroupPageable(int skip, int top, String orderBy);
	
	public Page<RideGroupEntity> listRideGroupPageable(int skip, int top, String orderBy, String filter);
	
	public Page<RideGroupEntity> listRideGroupPageable(int skip, int top, String orderBy, String filter, EntityInfo parentEntity);
	
	public void createBulkRideGroup(List<RideGroupEntity> entities);

	public RideGroupBaseRepository getRepository();
	
	public void validateFilterColumns(Set<String> columns, List<Join> joinFields, String lastPath);
	
	public void validateCustomOrders(List<CustomOrder> customOrders);
	
}
