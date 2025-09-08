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

@Component("my_domain.my_service.AppUserDTOConverter")
@Lazy
public class AppUserDTOConverter {
	
	static final Logger logger = LoggerFactory.getLogger(AppUserDTOConverter.class);
	
	private RideGroupDTOConverter rideGroupDTOConverter;
	private ValidationDTOConverter validationDTOConverter;
	private RouteDTOConverter routeDTOConverter;
	private ReservationDTOConverter reservationDTOConverter;
	
	@Inject
	public void setRideGroupDTOConverter(RideGroupDTOConverter rideGroupDTOConverter) {
		this.rideGroupDTOConverter = rideGroupDTOConverter;
	}
	
	@Inject
	public void setValidationDTOConverter(ValidationDTOConverter validationDTOConverter) {
		this.validationDTOConverter = validationDTOConverter;
	}
	
	@Inject
	public void setRouteDTOConverter(RouteDTOConverter routeDTOConverter) {
		this.routeDTOConverter = routeDTOConverter;
	}
	
	@Inject
	public void setReservationDTOConverter(ReservationDTOConverter reservationDTOConverter) {
		this.reservationDTOConverter = reservationDTOConverter;
	}
	
	public AppUserEntity toEntity(AppUser dto, boolean createMethod) {
		AppUserEntity ret = toEntity(dto, new HashMap<>());
		if(createMethod){
			ret.defineAsNewEntity();
		}
		return ret;
	}

	public AppUserEntity toEntity(AppUser dto) {
		return toEntity(dto, new HashMap<>());
	}
	
	AppUserEntity toEntity(AppUser dto, java.util.Map<Object, Object> converted) {
		if (dto == null) {
			return null;
		}
		AppUserEntity entity = (AppUserEntity) converted.get(dto);
		if (entity != null) {
			return entity;
		}
		entity = new AppUserEntity();
		converted.put(dto, entity);
		return mergeEntity(entity, dto, converted);
	}
	
	public AppUserEntity mergeEntity(AppUserEntity entity, AppUser dto) {
		return mergeEntity(entity, dto, new HashMap<>());
	}
	
	AppUserEntity mergeEntity(AppUserEntity entity, AppUser dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.name != null) {
			entity.setName(dto.name);
		}
		if (dto.email != null) {
			entity.setEmail(dto.email);
		}
		if (dto.password != null) {
			entity.setPassword(dto.password);
		}
		if (dto.rideGroups != null) {
			entity.getRideGroups().forEach(rideGroupEntity -> rideGroupEntity.getAppUsers().remove(entity));
			entity.getRideGroups().clear();
			for (RideGroupEntity detail : rideGroupDTOConverter.toEntityList(dto.rideGroups, converted)) {
				entity.addToRideGroups(detail);
			}
		}
		
		if (dto.documents != null) {
			entity.setDocuments(validationDTOConverter.toEntityList(dto.documents, converted));
		}
		
		if (dto.routes != null) {
			entity.getRoutes().clear();
			for (RouteEntity detail : routeDTOConverter.toEntityList(dto.routes, converted)) {
				entity.addToRoutes(detail);
			}
		}
		
		if (dto.reservations != null) {
			entity.getReservations().clear();
			for (ReservationEntity detail : reservationDTOConverter.toEntityList(dto.reservations, converted)) {
				entity.addToReservations(detail);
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
	
	public AppUserEntity updateEntity(AppUserEntity entity, AppUser dto) {
		return updateEntity(entity, dto, new HashMap<>());
	}

	AppUserEntity updateEntity(AppUserEntity entity, AppUser dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		entity.setName(dto.name);
		entity.setEmail(dto.email);
		entity.setPassword(dto.password);
		if (dto.rideGroups != null) {
			entity.getRideGroups().forEach(rideGroupEntity -> rideGroupEntity.getAppUsers().remove(entity));
			entity.getRideGroups().clear();
			for (RideGroupEntity detail : rideGroupDTOConverter.toEntityList(dto.rideGroups, converted)) {
				entity.addToRideGroups(detail);
			}
		}
		
		entity.setDocuments(validationDTOConverter.toEntityList(dto.documents, converted));
		
		if (dto.routes != null) {
			entity.getRoutes().clear();
			for (RouteEntity detail : routeDTOConverter.toEntityList(dto.routes, converted)) {
				entity.addToRoutes(detail);
			}
		}
		
		if (dto.reservations != null) {
			entity.getReservations().clear();
			for (ReservationEntity detail : reservationDTOConverter.toEntityList(dto.reservations, converted)) {
				entity.addToReservations(detail);
			}
		}
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		return entity;
	}
	
	public java.util.List<AppUserEntity> toEntityList(java.util.List<AppUser> dtos) {
		return toEntityList(dtos, new HashMap<>());
	}
	
	java.util.List<AppUserEntity> toEntityList(java.util.List<AppUser> dtos, java.util.Map<Object, Object> converted) {
		java.util.List<AppUserEntity> entities = null;
		if (dtos != null) {
			entities = dtos.stream().map(dto -> toEntity(dto, converted)).collect(Collectors.toList());
		}	
		return entities;
	}
	
	public AppUser toDTO(AppUserEntity entity) {
		return toDTO(entity, new HashMap<>());
	}
	
	AppUser toDTO(AppUserEntity entity, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		AppUser dto = (AppUser) converted.get(entity);
		if (dto != null) {
			return dto;
		}
        dto = new AppUser();
        converted.put(entity, dto);

		dto.id = entity.getId() != null ? entity.getId().toString() : null;
		dto.name = entity.getName();
		dto.email = entity.getEmail();
		dto.password = entity.getPassword();
		dto.rideGroups = rideGroupDTOConverter.toDTOList(entity.getRideGroups(), converted);
		dto.documents = validationDTOConverter.toDTOList(entity.getDocuments(), converted);
		dto.routes = routeDTOConverter.toDTOList(entity.getRoutes(), converted);
		dto.reservations = reservationDTOConverter.toDTOList(entity.getReservations(), converted);
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
	
	public AppUser toDTO(AppUserEntity entity, List<String> displayFields) {
		return toDTO(entity, displayFields, new HashMap<>());
	}
	
	AppUser toDTO(AppUserEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}
		
		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));
		
        AppUser dto = new AppUser();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		if (displayFields.stream().anyMatch(displayField -> "name".equals(displayField) || "*".equals(displayField))) {
			dto.name = entity.getName();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "email".equals(displayField) || "*".equals(displayField))) {
			dto.email = entity.getEmail();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "password".equals(displayField) || "*".equals(displayField))) {
			dto.password = entity.getPassword();
		}
		
		List<String> rideGroupsDisplayFields = displayFields.stream()
			.filter(displayField -> displayField.trim().startsWith("rideGroups.")).map(f -> f.substring("rideGroups.".length() + f.indexOf("rideGroups.")).trim()).collect(Collectors.toList());
		if (!rideGroupsDisplayFields.isEmpty()) {
			dto.rideGroups = new java.util.ArrayList<>();
			for (RideGroupEntity rideGroupEntity : entity.getRideGroups()) {
				dto.rideGroups.add(rideGroupDTOConverter.toDTO(rideGroupEntity, rideGroupsDisplayFields, converted));
			}
		}
		
		List<String> documentsDisplayFields = displayFields.stream()
			.filter(displayField -> displayField.trim().startsWith("documents.")).map(f -> f.substring("documents.".length() + f.indexOf("documents.")).trim()).collect(Collectors.toList());
		if (!documentsDisplayFields.isEmpty()) {
			dto.documents = new java.util.ArrayList<>();
			for (ValidationEntity validationEntity : entity.getDocuments()) {
				dto.documents.add(validationDTOConverter.toDTO(validationEntity, documentsDisplayFields, converted));
			}
		}
		
		List<String> routesDisplayFields = displayFields.stream()
			.filter(displayField -> displayField.trim().startsWith("routes.")).map(f -> f.substring("routes.".length() + f.indexOf("routes.")).trim()).collect(Collectors.toList());
		if (!routesDisplayFields.isEmpty()) {
			dto.routes = new java.util.ArrayList<>();
			for (RouteEntity routeEntity : entity.getRoutes()) {
				dto.routes.add(routeDTOConverter.toDTO(routeEntity, routesDisplayFields, converted));
			}
		}
		
		List<String> reservationsDisplayFields = displayFields.stream()
			.filter(displayField -> displayField.trim().startsWith("reservations.")).map(f -> f.substring("reservations.".length() + f.indexOf("reservations.")).trim()).collect(Collectors.toList());
		if (!reservationsDisplayFields.isEmpty()) {
			dto.reservations = new java.util.ArrayList<>();
			for (ReservationEntity reservationEntity : entity.getReservations()) {
				dto.reservations.add(reservationDTOConverter.toDTO(reservationEntity, reservationsDisplayFields, converted));
			}
		}
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
    
    AppUser toDTOforRelation(AppUserEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}

		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));

        AppUser dto = new AppUser();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		if (displayFields.stream().anyMatch(displayField -> "name".equals(displayField) || "*".equals(displayField))) {
			dto.name = entity.getName();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "email".equals(displayField) || "*".equals(displayField))) {
			dto.email = entity.getEmail();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "password".equals(displayField) || "*".equals(displayField))) {
			dto.password = entity.getPassword();
		}
		
		
		
		
        return dto;
    }
    
    public java.util.List<AppUser> toDTOList(java.util.List<AppUserEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<AppUser> toDTOList(java.util.List<AppUserEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<AppUser> dtos = null;
    	if (entities != null) {
    		dtos = entities.stream().map(entity -> toDTO(entity, converted)).collect(Collectors.toList());
    	}
    	return dtos;
    }
    
    public java.util.List<AppUser> toDTOList(java.util.Set<AppUserEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<AppUser> toDTOList(java.util.Set<AppUserEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<AppUser> dtos = null;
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
	
	private void treatJsonPath(AppUserEntity entity, JsonPatch jsonPatch) {
		if (!JsonPatch.REMOVE_OPERATION.equals(jsonPatch.getOp())){
			return;
		}
		
		if("id".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setId(null);
		}
		if("name".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setName(null);
		}
		if("email".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setEmail(null);
		}
		if("password".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setPassword(null);
		}
		if("rideGroups".equals(jsonPatch.getPath().replace("/", ""))) {
			for (RideGroupEntity e : new java.util.ArrayList<>(entity.getRideGroups())) {
				entity.removeFromRideGroups(e);
			}
		}
		if("documents".equals(jsonPatch.getPath().replace("/", ""))) {
			for (ValidationEntity e : new java.util.ArrayList<>(entity.getDocuments())) {
				entity.removeFromDocuments(e);
			}
		}
		if("routes".equals(jsonPatch.getPath().replace("/", ""))) {
			for (RouteEntity e : new java.util.ArrayList<>(entity.getRoutes())) {
				entity.removeFromRoutes(e);
			}
		}
		if("reservations".equals(jsonPatch.getPath().replace("/", ""))) {
			for (ReservationEntity e : new java.util.ArrayList<>(entity.getReservations())) {
				entity.removeFromReservations(e);
			}
		}
	}
}
