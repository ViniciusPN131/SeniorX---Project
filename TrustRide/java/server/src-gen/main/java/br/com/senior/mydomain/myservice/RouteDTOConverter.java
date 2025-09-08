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

@Component("my_domain.my_service.RouteDTOConverter")
@Lazy
public class RouteDTOConverter {
	
	static final Logger logger = LoggerFactory.getLogger(RouteDTOConverter.class);
	
	private RideGroupDTOConverter rideGroupDTOConverter;
	private AppUserDTOConverter appUserDTOConverter;
	private AddressDTOConverter addressDTOConverter;
	private RouteScheduleDTOConverter routeScheduleDTOConverter;
	
	@Inject
	public void setRideGroupDTOConverter(RideGroupDTOConverter rideGroupDTOConverter) {
		this.rideGroupDTOConverter = rideGroupDTOConverter;
	}
	
	@Inject
	public void setAppUserDTOConverter(AppUserDTOConverter appUserDTOConverter) {
		this.appUserDTOConverter = appUserDTOConverter;
	}
	
	@Inject
	public void setAddressDTOConverter(AddressDTOConverter addressDTOConverter) {
		this.addressDTOConverter = addressDTOConverter;
	}
	
	@Inject
	public void setRouteScheduleDTOConverter(RouteScheduleDTOConverter routeScheduleDTOConverter) {
		this.routeScheduleDTOConverter = routeScheduleDTOConverter;
	}
	
	public RouteEntity toEntity(Route dto, boolean createMethod) {
		RouteEntity ret = toEntity(dto, new HashMap<>());
		if(createMethod){
			ret.defineAsNewEntity();
		}
		return ret;
	}

	public RouteEntity toEntity(Route dto) {
		return toEntity(dto, new HashMap<>());
	}
	
	RouteEntity toEntity(Route dto, java.util.Map<Object, Object> converted) {
		if (dto == null) {
			return null;
		}
		RouteEntity entity = (RouteEntity) converted.get(dto);
		if (entity != null) {
			return entity;
		}
		entity = new RouteEntity();
		converted.put(dto, entity);
		return mergeEntity(entity, dto, converted);
	}
	
	public RouteEntity mergeEntity(RouteEntity entity, Route dto) {
		return mergeEntity(entity, dto, new HashMap<>());
	}
	
	RouteEntity mergeEntity(RouteEntity entity, Route dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.rideGroup != null) {
			entity.setRideGroup(rideGroupDTOConverter.toEntity(dto.rideGroup, converted));
		}
		
		if (dto.driver != null) {
			entity.setDriver(appUserDTOConverter.toEntity(dto.driver, converted));
		}
		
		if (dto.origin != null) {
			entity.setOrigin(addressDTOConverter.toEntity(dto.origin, converted));
		}
		
		if (dto.direction != null) {
			entity.setDirection(dto.direction);
		}
		if (dto.totalSeats != null) {
			entity.setTotalSeats(dto.totalSeats);
		}
		// For composition attributes only not null attributes will be set to parent. You should use PUT/PATCH parent/{id}/child/{id} instead.
		if (dto.routeSchedules != null) {
			if (dto.routeSchedules.isEmpty()) {
				final java.util.List<RouteScheduleEntity> listRouteSchedules = new java.util.ArrayList<>();
				listRouteSchedules.addAll(entity.getRouteSchedules());
				for (RouteScheduleEntity detail : listRouteSchedules) {
					entity.removeFromRouteSchedules(detail);
				}
			} else {
				for (RouteScheduleEntity detail : routeScheduleDTOConverter.toEntityList(dto.routeSchedules, converted)) {
					entity.addToRouteSchedules(detail);
				}
			}
		}
		
		if (dto.createdAt != null) {
			entity.setCreatedAt(dto.createdAt);
		}
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		
        for (JsonPatch jsonPatch : dto.getJsonPatches()) {
            treatJsonPath(entity, jsonPatch);
        }
		
		return entity;
	}
	
	public RouteEntity updateEntity(RouteEntity entity, Route dto) {
		return updateEntity(entity, dto, new HashMap<>());
	}

	RouteEntity updateEntity(RouteEntity entity, Route dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		entity.setRideGroup(rideGroupDTOConverter.toEntity(dto.rideGroup, converted));
		
		entity.setDriver(appUserDTOConverter.toEntity(dto.driver, converted));
		
		entity.setOrigin(addressDTOConverter.toEntity(dto.origin, converted));
		
		entity.setDirection(dto.direction);
		entity.setTotalSeats(dto.totalSeats);
		// For composition attributes only not null attributes will be set to parent. You should use PUT/PATCH parent/{id}/child/{id} instead.
		if (dto.routeSchedules != null) {
			if (dto.routeSchedules.isEmpty()) {
				final java.util.List<RouteScheduleEntity> listRouteSchedules = new java.util.ArrayList<>();
				listRouteSchedules.addAll(entity.getRouteSchedules());
				for (RouteScheduleEntity detail : listRouteSchedules) {
					entity.removeFromRouteSchedules(detail);
				}
			} else {
				for (RouteScheduleEntity detail : routeScheduleDTOConverter.toEntityList(dto.routeSchedules, converted)) {
					entity.addToRouteSchedules(detail);
				}
			}
		}
		
		entity.setCreatedAt(dto.createdAt);
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		return entity;
	}
	
	public java.util.List<RouteEntity> toEntityList(java.util.List<Route> dtos) {
		return toEntityList(dtos, new HashMap<>());
	}
	
	java.util.List<RouteEntity> toEntityList(java.util.List<Route> dtos, java.util.Map<Object, Object> converted) {
		java.util.List<RouteEntity> entities = null;
		if (dtos != null) {
			entities = dtos.stream().map(dto -> toEntity(dto, converted)).collect(Collectors.toList());
		}	
		return entities;
	}
	
	public Route toDTO(RouteEntity entity) {
		return toDTO(entity, new HashMap<>());
	}
	
	Route toDTO(RouteEntity entity, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		Route dto = (Route) converted.get(entity);
		if (dto != null) {
			return dto;
		}
        dto = new Route();
        converted.put(entity, dto);

		dto.id = entity.getId() != null ? entity.getId().toString() : null;
		dto.rideGroup = rideGroupDTOConverter.toDTO(entity.getRideGroup(), converted);
		dto.driver = appUserDTOConverter.toDTO(entity.getDriver(), converted);
		dto.origin = addressDTOConverter.toDTO(entity.getOrigin(), converted);
		dto.direction = entity.getDirection();
		dto.totalSeats = entity.getTotalSeats();
		dto.routeSchedules = routeScheduleDTOConverter.toDTOList(entity.getRouteSchedules(), converted);
		dto.createdAt = entity.getCreatedAt();
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
	
	public Route toDTO(RouteEntity entity, List<String> displayFields) {
		return toDTO(entity, displayFields, new HashMap<>());
	}
	
	Route toDTO(RouteEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}
		
		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));
		
        Route dto = new Route();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		List<String> rideGroupDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("rideGroup.")).map(f -> f.substring("rideGroup.".length() + f.indexOf("rideGroup.")).trim()).collect(Collectors.toList());
		if (!rideGroupDisplayFields.isEmpty()) {
			dto.rideGroup = rideGroupDTOConverter.toDTO(entity.getRideGroup(), rideGroupDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		List<String> driverDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("driver.")).map(f -> f.substring("driver.".length() + f.indexOf("driver.")).trim()).collect(Collectors.toList());
		if (!driverDisplayFields.isEmpty()) {
			dto.driver = appUserDTOConverter.toDTO(entity.getDriver(), driverDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		List<String> originDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("origin.")).map(f -> f.substring("origin.".length() + f.indexOf("origin.")).trim()).collect(Collectors.toList());
		if (!originDisplayFields.isEmpty()) {
			dto.origin = addressDTOConverter.toDTO(entity.getOrigin(), originDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		if (displayFields.stream().anyMatch(displayField -> "direction".equals(displayField) || "*".equals(displayField))) {
			dto.direction = entity.getDirection();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "totalSeats".equals(displayField) || "*".equals(displayField))) {
			dto.totalSeats = entity.getTotalSeats();
		}
		
		List<String> routeSchedulesDisplayFields = displayFields.stream()
			.filter(displayField -> displayField.trim().startsWith("routeSchedules.")).map(f -> f.substring("routeSchedules.".length() + f.indexOf("routeSchedules.")).trim()).collect(Collectors.toList());
		if (!routeSchedulesDisplayFields.isEmpty()) {
			dto.routeSchedules = new java.util.ArrayList<>();
			for (RouteScheduleEntity routeScheduleEntity : entity.getRouteSchedules()) {
				dto.routeSchedules.add(routeScheduleDTOConverter.toDTO(routeScheduleEntity, routeSchedulesDisplayFields, converted));
			}
		}
		
		if (displayFields.stream().anyMatch(displayField -> "createdAt".equals(displayField) || "*".equals(displayField))) {
			dto.createdAt = entity.getCreatedAt();
		}
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
    
    Route toDTOforRelation(RouteEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}

		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));

        Route dto = new Route();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		
		
		
		if (displayFields.stream().anyMatch(displayField -> "direction".equals(displayField) || "*".equals(displayField))) {
			dto.direction = entity.getDirection();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "totalSeats".equals(displayField) || "*".equals(displayField))) {
			dto.totalSeats = entity.getTotalSeats();
		}
		
		
		if (displayFields.stream().anyMatch(displayField -> "createdAt".equals(displayField) || "*".equals(displayField))) {
			dto.createdAt = entity.getCreatedAt();
		}
        return dto;
    }
    
    public java.util.List<Route> toDTOList(java.util.List<RouteEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<Route> toDTOList(java.util.List<RouteEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<Route> dtos = null;
    	if (entities != null) {
    		dtos = entities.stream().map(entity -> toDTO(entity, converted)).collect(Collectors.toList());
    	}
    	return dtos;
    }
    
    public java.util.List<Route> toDTOList(java.util.Set<RouteEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<Route> toDTOList(java.util.Set<RouteEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<Route> dtos = null;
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
	
	private void treatJsonPath(RouteEntity entity, JsonPatch jsonPatch) {
		if (!JsonPatch.REMOVE_OPERATION.equals(jsonPatch.getOp())){
			return;
		}
		
		if("id".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setId(null);
		}
		if("rideGroup".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setRideGroup(null);
		}
		if("driver".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setDriver(null);
		}
		if("origin".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setOrigin(null);
		}
		if("direction".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setDirection(null);
		}
		if("totalSeats".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setTotalSeats(null);
		}
		if("routeSchedules".equals(jsonPatch.getPath().replace("/", ""))) {
			for (RouteScheduleEntity e : new java.util.ArrayList<>(entity.getRouteSchedules())) {
				entity.removeFromRouteSchedules(e);
			}
		}
		if("createdAt".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setCreatedAt(null);
		}
	}
}
