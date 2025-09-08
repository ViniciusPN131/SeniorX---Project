/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.persistence.Id;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Lazy;

@Component("my_domain.my_service.ValidationDTOConverter")
@Lazy
public class ValidationDTOConverter {
	
	static final Logger logger = LoggerFactory.getLogger(ValidationDTOConverter.class);
	
	private AppUserDTOConverter appUserDTOConverter;
	
	@Inject
	public void setAppUserDTOConverter(AppUserDTOConverter appUserDTOConverter) {
		this.appUserDTOConverter = appUserDTOConverter;
	}
	
	public ValidationEntity toEntity(Validation dto, boolean createMethod) {
		ValidationEntity ret = toEntity(dto, new HashMap<>());
		if(createMethod){
			ret.defineAsNewEntity();
		}
		return ret;
	}

	public ValidationEntity toEntity(Validation dto) {
		return toEntity(dto, new HashMap<>());
	}
	
	ValidationEntity toEntity(Validation dto, java.util.Map<Object, Object> converted) {
		if (dto == null) {
			return null;
		}
		ValidationEntity entity = (ValidationEntity) converted.get(dto);
		if (entity != null) {
			return entity;
		}
		entity = new ValidationEntity();
		converted.put(dto, entity);
		return mergeEntity(entity, dto, converted);
	}
	
	public ValidationEntity mergeEntity(ValidationEntity entity, Validation dto) {
		return mergeEntity(entity, dto, new HashMap<>());
	}
	
	ValidationEntity mergeEntity(ValidationEntity entity, Validation dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.appUser != null) {
			entity.setAppUser(appUserDTOConverter.toEntity(dto.appUser, converted));
		}
		
		if (dto.validation != null) {
			entity.setValidation(dto.validation);
		}
		if (dto.documentCode != null) {
			entity.setDocumentCode(dto.documentCode);
		}
		if (dto.status != null) {
			entity.setStatus(dto.status);
		}
		if (dto.validationDate != null) {
			entity.setValidationDate(dto.validationDate);
		}
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		
        for (JsonPatch jsonPatch : dto.getJsonPatches()) {
            treatJsonPath(entity, jsonPatch);
        }
		
		return entity;
	}
	
	public ValidationEntity updateEntity(ValidationEntity entity, Validation dto) {
		return updateEntity(entity, dto, new HashMap<>());
	}

	ValidationEntity updateEntity(ValidationEntity entity, Validation dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		entity.setAppUser(appUserDTOConverter.toEntity(dto.appUser, converted));
		
		entity.setValidation(dto.validation);
		entity.setDocumentCode(dto.documentCode);
		entity.setStatus(dto.status);
		entity.setValidationDate(dto.validationDate);
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		return entity;
	}
	
	public java.util.List<ValidationEntity> toEntityList(java.util.List<Validation> dtos) {
		return toEntityList(dtos, new HashMap<>());
	}
	
	java.util.List<ValidationEntity> toEntityList(java.util.List<Validation> dtos, java.util.Map<Object, Object> converted) {
		java.util.List<ValidationEntity> entities = null;
		if (dtos != null) {
			entities = dtos.stream().map(dto -> toEntity(dto, converted)).collect(Collectors.toList());
		}	
		return entities;
	}
	
	public Validation toDTO(ValidationEntity entity) {
		return toDTO(entity, new HashMap<>());
	}
	
	Validation toDTO(ValidationEntity entity, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		Validation dto = (Validation) converted.get(entity);
		if (dto != null) {
			return dto;
		}
        dto = new Validation();
        converted.put(entity, dto);

		dto.id = entity.getId() != null ? entity.getId().toString() : null;
		dto.appUser = appUserDTOConverter.toDTO(entity.getAppUser(), converted);
		dto.validation = entity.getValidation();
		dto.documentCode = entity.getDocumentCode();
		dto.status = entity.getStatus();
		dto.validationDate = entity.getValidationDate();
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
	
	public Validation toDTO(ValidationEntity entity, List<String> displayFields) {
		return toDTO(entity, displayFields, new HashMap<>());
	}
	
	Validation toDTO(ValidationEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}
		
		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));
		
        Validation dto = new Validation();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		List<String> appUserDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("appUser.")).map(f -> f.substring("appUser.".length() + f.indexOf("appUser.")).trim()).collect(Collectors.toList());
		if (!appUserDisplayFields.isEmpty()) {
			dto.appUser = appUserDTOConverter.toDTO(entity.getAppUser(), appUserDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		if (displayFields.stream().anyMatch(displayField -> "validation".equals(displayField) || "*".equals(displayField))) {
			dto.validation = entity.getValidation();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "documentCode".equals(displayField) || "*".equals(displayField))) {
			dto.documentCode = entity.getDocumentCode();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "status".equals(displayField) || "*".equals(displayField))) {
			dto.status = entity.getStatus();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "validationDate".equals(displayField) || "*".equals(displayField))) {
			dto.validationDate = entity.getValidationDate();
		}
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
    
    Validation toDTOforRelation(ValidationEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}

		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));

        Validation dto = new Validation();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		
		if (displayFields.stream().anyMatch(displayField -> "validation".equals(displayField) || "*".equals(displayField))) {
			dto.validation = entity.getValidation();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "documentCode".equals(displayField) || "*".equals(displayField))) {
			dto.documentCode = entity.getDocumentCode();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "status".equals(displayField) || "*".equals(displayField))) {
			dto.status = entity.getStatus();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "validationDate".equals(displayField) || "*".equals(displayField))) {
			dto.validationDate = entity.getValidationDate();
		}
        return dto;
    }
    
    public java.util.List<Validation> toDTOList(java.util.List<ValidationEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<Validation> toDTOList(java.util.List<ValidationEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<Validation> dtos = null;
    	if (entities != null) {
    		dtos = entities.stream().map(entity -> toDTO(entity, converted)).collect(Collectors.toList());
    	}
    	return dtos;
    }
    
    public java.util.List<Validation> toDTOList(java.util.Set<ValidationEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<Validation> toDTOList(java.util.Set<ValidationEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<Validation> dtos = null;
    	if (entities != null) {
    		dtos = entities.stream().map(entity -> toDTO(entity, converted)).collect(Collectors.toList());
    	}
    	return dtos;
    }
    
        
	private static Set<Field> findFields(Class<?> clazz, Class<? extends Annotation> ann) {
		Set<Field> set = new HashSet<>();
		Class<?> c = clazz;
		while (c != null) {
			for (Field field : c.getDeclaredFields()) {
				if (field.isAnnotationPresent(ann)) {
					set.add(field);
				}
			}
			c = c.getSuperclass();
		}
		return set;
	}
	
	private void treatJsonPath(ValidationEntity entity, JsonPatch jsonPatch) {
		if (!JsonPatch.REMOVE_OPERATION.equals(jsonPatch.getOp())){
			return;
		}
		
		if("id".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setId(null);
		}
		if("appUser".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setAppUser(null);
		}
		if("validation".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setValidation(null);
		}
		if("documentCode".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setDocumentCode(null);
		}
		if("status".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setStatus(null);
		}
		if("validationDate".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setValidationDate(null);
		}
	}
}
