/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;
import br.com.senior.mydomain.myservice.AppUser.Id;
import br.com.senior.messaging.customspringdata.EntityInfo;
import br.com.senior.springbatchintegration.importer.CrudService;
import br.com.senior.messaging.customspringdata.CustomOrder;
import java.util.Set;
import br.com.senior.messaging.customspringdata.Join;
import org.springframework.data.domain.Page;

public interface AppUserCrudService extends CrudService<AppUserEntity> {
	
	public AppUserEntity createAppUser(AppUserEntity toCreate);
	
	@Deprecated
	public AppUserEntity createMergeAppUser(AppUserEntity toCreateMerge);
	
	public AppUserEntity updateAppUser(AppUserEntity toUpdate);
	
	@Deprecated
	public AppUserEntity updateMergeAppUser(AppUserEntity toUpdateMerge);
	
	public void deleteAppUser(Id id);
	
	public AppUserEntity retrieveAppUser(Id id);
	
	@Deprecated
	public List<AppUserEntity> listAppUser(int skip, int top);
	
	public Page<AppUserEntity> listAppUserPageable(int skip, int top);
	
	public Page<AppUserEntity> listAppUserPageable(int skip, int top, String orderBy);
	
	public Page<AppUserEntity> listAppUserPageable(int skip, int top, String orderBy, String filter);
	
	public Page<AppUserEntity> listAppUserPageable(int skip, int top, String orderBy, String filter, EntityInfo parentEntity);
	
	public void createBulkAppUser(List<AppUserEntity> entities);

	public AppUserBaseRepository getRepository();
	
	public void validateFilterColumns(Set<String> columns, List<Join> joinFields, String lastPath);
	
	public void validateCustomOrders(List<CustomOrder> customOrders);
	
}
