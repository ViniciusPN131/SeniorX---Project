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

@Component("my_domain.my_service.RideGroupDTOConverter")
@Lazy
public class RideGroupDTOConverter {
	
	static final Logger logger = LoggerFactory.getLogger(RideGroupDTOConverter.class);
	
	private AddressDTOConverter addressDTOConverter;
	private AppUserDTOConverter appUserDTOConverter;
	private RouteDTOConverter routeDTOConverter;
	
	@Inject
	public void setAddressDTOConverter(AddressDTOConverter addressDTOConverter) {
		this.addressDTOConverter = addressDTOConverter;
	}
	
	@Inject
	public void setAppUserDTOConverter(AppUserDTOConverter appUserDTOConverter) {
		this.appUserDTOConverter = appUserDTOConverter;
	}
	
	@Inject
	public void setRouteDTOConverter(RouteDTOConverter routeDTOConverter) {
		this.routeDTOConverter = routeDTOConverter;
	}
	
	public RideGroupEntity toEntity(RideGroup dto, boolean createMethod) {
		RideGroupEntity ret = toEntity(dto, new HashMap<>());
		if(createMethod){
			ret.defineAsNewEntity();
		}
		return ret;
	}

	public RideGroupEntity toEntity(RideGroup dto) {
		return toEntity(dto, new HashMap<>());
	}
	
	RideGroupEntity toEntity(RideGroup dto, java.util.Map<Object, Object> converted) {
		if (dto == null) {
			return null;
		}
		RideGroupEntity entity = (RideGroupEntity) converted.get(dto);
		if (entity != null) {
			return entity;
		}
		entity = new RideGroupEntity();
		converted.put(dto, entity);
		return mergeEntity(entity, dto, converted);
	}
	
	public RideGroupEntity mergeEntity(RideGroupEntity entity, RideGroup dto) {
		return mergeEntity(entity, dto, new HashMap<>());
	}
	
	RideGroupEntity mergeEntity(RideGroupEntity entity, RideGroup dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.name != null) {
			entity.setName(dto.name);
		}
		if (dto.destination != null) {
			entity.setDestination(addressDTOConverter.toEntity(dto.destination, converted));
		}
		
		if (dto.appUsers != null) {
			entity.getAppUsers().clear();
			for (AppUserEntity detail : appUserDTOConverter.toEntityList(dto.appUsers, converted)) {
				entity.addToAppUsers(detail);
			}
		}
		
		if (dto.admin != null) {
			entity.setAdmin(appUserDTOConverter.toEntity(dto.admin, converted));
		}
		
		// For composition attributes only not null attributes will be set to parent. You should use PUT/PATCH parent/{id}/child/{id} instead.
		if (dto.routes != null) {
			if (dto.routes.isEmpty()) {
				final java.util.List<RouteEntity> listRoutes = new java.util.ArrayList<>();
				listRoutes.addAll(entity.getRoutes());
				for (RouteEntity detail : listRoutes) {
					entity.removeFromRoutes(detail);
				}
			} else {
				for (RouteEntity detail : routeDTOConverter.toEntityList(dto.routes, converted)) {
					entity.addToRoutes(detail);
				}
			}
		}
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		
        for (JsonPatch jsonPatch : dto.getJsonPatches()) {
            treatJsonPath(entity, jsonPatch);
        }
		
		return entity;
	}
	
	public RideGroupEntity updateEntity(RideGroupEntity entity, RideGroup dto) {
		return updateEntity(entity, dto, new HashMap<>());
	}

	RideGroupEntity updateEntity(RideGroupEntity entity, RideGroup dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		entity.setName(dto.name);
		entity.setDestination(addressDTOConverter.toEntity(dto.destination, converted));
		
		if (dto.appUsers != null) {
			entity.getAppUsers().clear();
			for (AppUserEntity detail : appUserDTOConverter.toEntityList(dto.appUsers, converted)) {
				entity.addToAppUsers(detail);
			}
		}
		
		entity.setAdmin(appUserDTOConverter.toEntity(dto.admin, converted));
		
		// For composition attributes only not null attributes will be set to parent. You should use PUT/PATCH parent/{id}/child/{id} instead.
		if (dto.routes != null) {
			if (dto.routes.isEmpty()) {
				final java.util.List<RouteEntity> listRoutes = new java.util.ArrayList<>();
				listRoutes.addAll(entity.getRoutes());
				for (RouteEntity detail : listRoutes) {
					entity.removeFromRoutes(detail);
				}
			} else {
				for (RouteEntity detail : routeDTOConverter.toEntityList(dto.routes, converted)) {
					entity.addToRoutes(detail);
				}
			}
		}
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		return entity;
	}
	
	public java.util.List<RideGroupEntity> toEntityList(java.util.List<RideGroup> dtos) {
		return toEntityList(dtos, new HashMap<>());
	}
	
	java.util.List<RideGroupEntity> toEntityList(java.util.List<RideGroup> dtos, java.util.Map<Object, Object> converted) {
		java.util.List<RideGroupEntity> entities = null;
		if (dtos != null) {
			entities = dtos.stream().map(dto -> toEntity(dto, converted)).collect(Collectors.toList());
		}	
		return entities;
	}
	
	public RideGroup toDTO(RideGroupEntity entity) {
		return toDTO(entity, new HashMap<>());
	}
	
	RideGroup toDTO(RideGroupEntity entity, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		RideGroup dto = (RideGroup) converted.get(entity);
		if (dto != null) {
			return dto;
		}
        dto = new RideGroup();
        converted.put(entity, dto);

		dto.id = entity.getId() != null ? entity.getId().toString() : null;
		dto.name = entity.getName();
		dto.destination = addressDTOConverter.toDTO(entity.getDestination(), converted);
		dto.appUsers = appUserDTOConverter.toDTOList(entity.getAppUsers(), converted);
		dto.admin = appUserDTOConverter.toDTO(entity.getAdmin(), converted);
		dto.routes = routeDTOConverter.toDTOList(entity.getRoutes(), converted);
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
	
	public RideGroup toDTO(RideGroupEntity entity, List<String> displayFields) {
		return toDTO(entity, displayFields, new HashMap<>());
	}
	
	RideGroup toDTO(RideGroupEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}
		
		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));
		
        RideGroup dto = new RideGroup();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		if (displayFields.stream().anyMatch(displayField -> "name".equals(displayField) || "*".equals(displayField))) {
			dto.name = entity.getName();
		}
		
		List<String> destinationDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("destination.")).map(f -> f.substring("destination.".length() + f.indexOf("destination.")).trim()).collect(Collectors.toList());
		if (!destinationDisplayFields.isEmpty()) {
			dto.destination = addressDTOConverter.toDTO(entity.getDestination(), destinationDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		List<String> appUsersDisplayFields = displayFields.stream()
			.filter(displayField -> displayField.trim().startsWith("appUsers.")).map(f -> f.substring("appUsers.".length() + f.indexOf("appUsers.")).trim()).collect(Collectors.toList());
		if (!appUsersDisplayFields.isEmpty()) {
			dto.appUsers = new java.util.ArrayList<>();
			for (AppUserEntity appUserEntity : entity.getAppUsers()) {
				dto.appUsers.add(appUserDTOConverter.toDTO(appUserEntity, appUsersDisplayFields, converted));
			}
		}
		
		List<String> adminDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("admin.")).map(f -> f.substring("admin.".length() + f.indexOf("admin.")).trim()).collect(Collectors.toList());
		if (!adminDisplayFields.isEmpty()) {
			dto.admin = appUserDTOConverter.toDTO(entity.getAdmin(), adminDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		List<String> routesDisplayFields = displayFields.stream()
			.filter(displayField -> displayField.trim().startsWith("routes.")).map(f -> f.substring("routes.".length() + f.indexOf("routes.")).trim()).collect(Collectors.toList());
		if (!routesDisplayFields.isEmpty()) {
			dto.routes = new java.util.ArrayList<>();
			for (RouteEntity routeEntity : entity.getRoutes()) {
				dto.routes.add(routeDTOConverter.toDTO(routeEntity, routesDisplayFields, converted));
			}
		}
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
    
    RideGroup toDTOforRelation(RideGroupEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}

		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));

        RideGroup dto = new RideGroup();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		if (displayFields.stream().anyMatch(displayField -> "name".equals(displayField) || "*".equals(displayField))) {
			dto.name = entity.getName();
		}
		
		
		
		
        return dto;
    }
    
    public java.util.List<RideGroup> toDTOList(java.util.List<RideGroupEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<RideGroup> toDTOList(java.util.List<RideGroupEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<RideGroup> dtos = null;
    	if (entities != null) {
    		dtos = entities.stream().map(entity -> toDTO(entity, converted)).collect(Collectors.toList());
    	}
    	return dtos;
    }
    
    public java.util.List<RideGroup> toDTOList(java.util.Set<RideGroupEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<RideGroup> toDTOList(java.util.Set<RideGroupEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<RideGroup> dtos = null;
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
	
	private void treatJsonPath(RideGroupEntity entity, JsonPatch jsonPatch) {
		if (!JsonPatch.REMOVE_OPERATION.equals(jsonPatch.getOp())){
			return;
		}
		
		if("id".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setId(null);
		}
		if("name".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setName(null);
		}
		if("destination".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setDestination(null);
		}
		if("appUsers".equals(jsonPatch.getPath().replace("/", ""))) {
			for (AppUserEntity e : new java.util.ArrayList<>(entity.getAppUsers())) {
				entity.removeFromAppUsers(e);
			}
		}
		if("admin".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setAdmin(null);
		}
		if("routes".equals(jsonPatch.getPath().replace("/", ""))) {
			for (RouteEntity e : new java.util.ArrayList<>(entity.getRoutes())) {
				entity.removeFromRoutes(e);
			}
		}
	}
}
