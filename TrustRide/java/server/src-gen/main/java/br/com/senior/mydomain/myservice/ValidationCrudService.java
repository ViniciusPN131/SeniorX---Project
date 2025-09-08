/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;
import br.com.senior.mydomain.myservice.Validation.Id;
import br.com.senior.messaging.customspringdata.EntityInfo;
import br.com.senior.springbatchintegration.importer.CrudService;
import br.com.senior.messaging.customspringdata.CustomOrder;
import java.util.Set;
import br.com.senior.messaging.customspringdata.Join;
import org.springframework.data.domain.Page;

public interface ValidationCrudService extends CrudService<ValidationEntity> {
	
	public ValidationEntity createValidation(ValidationEntity toCreate);
	
	@Deprecated
	public ValidationEntity createMergeValidation(ValidationEntity toCreateMerge);
	
	public ValidationEntity updateValidation(ValidationEntity toUpdate);
	
	@Deprecated
	public ValidationEntity updateMergeValidation(ValidationEntity toUpdateMerge);
	
	public void deleteValidation(Id id);
	
	public ValidationEntity retrieveValidation(Id id);
	
	@Deprecated
	public List<ValidationEntity> listValidation(int skip, int top);
	
	public Page<ValidationEntity> listValidationPageable(int skip, int top);
	
	public Page<ValidationEntity> listValidationPageable(int skip, int top, String orderBy);
	
	public Page<ValidationEntity> listValidationPageable(int skip, int top, String orderBy, String filter);
	
	public Page<ValidationEntity> listValidationPageable(int skip, int top, String orderBy, String filter, EntityInfo parentEntity);
	
	public void createBulkValidation(List<ValidationEntity> entities);

	public ValidationBaseRepository getRepository();
	
	public void validateFilterColumns(Set<String> columns, List<Join> joinFields, String lastPath);
	
	public void validateCustomOrders(List<CustomOrder> customOrders);
	
}
