/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;
import br.com.senior.mydomain.myservice.Address.Id;
import br.com.senior.springbatchintegration.importer.CrudService;
import br.com.senior.messaging.customspringdata.CustomOrder;
import java.util.Set;
import br.com.senior.messaging.customspringdata.Join;
import org.springframework.data.domain.Page;

public interface AddressCrudService extends CrudService<AddressEntity> {
	
	public AddressEntity createAddress(AddressEntity toCreate);
	
	@Deprecated
	public AddressEntity createMergeAddress(AddressEntity toCreateMerge);
	
	public AddressEntity updateAddress(AddressEntity toUpdate);
	
	@Deprecated
	public AddressEntity updateMergeAddress(AddressEntity toUpdateMerge);
	
	public void deleteAddress(Id id);
	
	public AddressEntity retrieveAddress(Id id);
	
	@Deprecated
	public List<AddressEntity> listAddress(int skip, int top);
	
	public Page<AddressEntity> listAddressPageable(int skip, int top);
	
	public Page<AddressEntity> listAddressPageable(int skip, int top, String orderBy);
	
	public Page<AddressEntity> listAddressPageable(int skip, int top, String orderBy, String filter);
	
	public void createBulkAddress(List<AddressEntity> entities);

	public AddressBaseRepository getRepository();
	
	public void validateFilterColumns(Set<String> columns, List<Join> joinFields, String lastPath);
	
	public void validateCustomOrders(List<CustomOrder> customOrders);
	
}
