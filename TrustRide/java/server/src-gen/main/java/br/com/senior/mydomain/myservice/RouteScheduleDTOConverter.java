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

@Component("my_domain.my_service.RouteScheduleDTOConverter")
@Lazy
public class RouteScheduleDTOConverter {
	
	static final Logger logger = LoggerFactory.getLogger(RouteScheduleDTOConverter.class);
	
	private RouteDTOConverter routeDTOConverter;
	private ReservationDTOConverter reservationDTOConverter;
	
	@Inject
	public void setRouteDTOConverter(RouteDTOConverter routeDTOConverter) {
		this.routeDTOConverter = routeDTOConverter;
	}
	
	@Inject
	public void setReservationDTOConverter(ReservationDTOConverter reservationDTOConverter) {
		this.reservationDTOConverter = reservationDTOConverter;
	}
	
	public RouteScheduleEntity toEntity(RouteSchedule dto, boolean createMethod) {
		RouteScheduleEntity ret = toEntity(dto, new HashMap<>());
		if(createMethod){
			ret.defineAsNewEntity();
		}
		return ret;
	}

	public RouteScheduleEntity toEntity(RouteSchedule dto) {
		return toEntity(dto, new HashMap<>());
	}
	
	RouteScheduleEntity toEntity(RouteSchedule dto, java.util.Map<Object, Object> converted) {
		if (dto == null) {
			return null;
		}
		RouteScheduleEntity entity = (RouteScheduleEntity) converted.get(dto);
		if (entity != null) {
			return entity;
		}
		entity = new RouteScheduleEntity();
		converted.put(dto, entity);
		return mergeEntity(entity, dto, converted);
	}
	
	public RouteScheduleEntity mergeEntity(RouteScheduleEntity entity, RouteSchedule dto) {
		return mergeEntity(entity, dto, new HashMap<>());
	}
	
	RouteScheduleEntity mergeEntity(RouteScheduleEntity entity, RouteSchedule dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.route != null) {
			entity.setRoute(routeDTOConverter.toEntity(dto.route, converted));
		}
		
		if (dto.dayOfWeek != null) {
			entity.setDayOfWeek(dto.dayOfWeek);
		}
		if (dto.departureTime != null) {
			entity.setDepartureTime(dto.departureTime);
		}
		// For composition attributes only not null attributes will be set to parent. You should use PUT/PATCH parent/{id}/child/{id} instead.
		if (dto.reservations != null) {
			if (dto.reservations.isEmpty()) {
				final java.util.List<ReservationEntity> listReservations = new java.util.ArrayList<>();
				listReservations.addAll(entity.getReservations());
				for (ReservationEntity detail : listReservations) {
					entity.removeFromReservations(detail);
				}
			} else {
				for (ReservationEntity detail : reservationDTOConverter.toEntityList(dto.reservations, converted)) {
					entity.addToReservations(detail);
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
	
	public RouteScheduleEntity updateEntity(RouteScheduleEntity entity, RouteSchedule dto) {
		return updateEntity(entity, dto, new HashMap<>());
	}

	RouteScheduleEntity updateEntity(RouteScheduleEntity entity, RouteSchedule dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.route != null) {
			entity.setRoute(routeDTOConverter.toEntity(dto.route, converted));
		}
		
		entity.setDayOfWeek(dto.dayOfWeek);
		entity.setDepartureTime(dto.departureTime);
		// For composition attributes only not null attributes will be set to parent. You should use PUT/PATCH parent/{id}/child/{id} instead.
		if (dto.reservations != null) {
			if (dto.reservations.isEmpty()) {
				final java.util.List<ReservationEntity> listReservations = new java.util.ArrayList<>();
				listReservations.addAll(entity.getReservations());
				for (ReservationEntity detail : listReservations) {
					entity.removeFromReservations(detail);
				}
			} else {
				for (ReservationEntity detail : reservationDTOConverter.toEntityList(dto.reservations, converted)) {
					entity.addToReservations(detail);
				}
			}
		}
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		return entity;
	}
	
	public java.util.List<RouteScheduleEntity> toEntityList(java.util.List<RouteSchedule> dtos) {
		return toEntityList(dtos, new HashMap<>());
	}
	
	java.util.List<RouteScheduleEntity> toEntityList(java.util.List<RouteSchedule> dtos, java.util.Map<Object, Object> converted) {
		java.util.List<RouteScheduleEntity> entities = null;
		if (dtos != null) {
			entities = dtos.stream().map(dto -> toEntity(dto, converted)).collect(Collectors.toList());
		}	
		return entities;
	}
	
	public RouteSchedule toDTO(RouteScheduleEntity entity) {
		return toDTO(entity, new HashMap<>());
	}
	
	RouteSchedule toDTO(RouteScheduleEntity entity, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		RouteSchedule dto = (RouteSchedule) converted.get(entity);
		if (dto != null) {
			return dto;
		}
        dto = new RouteSchedule();
        converted.put(entity, dto);

		dto.id = entity.getId() != null ? entity.getId().toString() : null;
		dto.route = routeDTOConverter.toDTO(entity.getRoute(), converted);
		dto.dayOfWeek = entity.getDayOfWeek();
		dto.departureTime = entity.getDepartureTime();
		dto.reservations = reservationDTOConverter.toDTOList(entity.getReservations(), converted);
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
	
	public RouteSchedule toDTO(RouteScheduleEntity entity, List<String> displayFields) {
		return toDTO(entity, displayFields, new HashMap<>());
	}
	
	RouteSchedule toDTO(RouteScheduleEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}
		
		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));
		
        RouteSchedule dto = new RouteSchedule();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		List<String> routeDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("route.")).map(f -> f.substring("route.".length() + f.indexOf("route.")).trim()).collect(Collectors.toList());
		if (!routeDisplayFields.isEmpty()) {
			dto.route = routeDTOConverter.toDTO(entity.getRoute(), routeDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		if (displayFields.stream().anyMatch(displayField -> "dayOfWeek".equals(displayField) || "*".equals(displayField))) {
			dto.dayOfWeek = entity.getDayOfWeek();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "departureTime".equals(displayField) || "*".equals(displayField))) {
			dto.departureTime = entity.getDepartureTime();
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
    
    RouteSchedule toDTOforRelation(RouteScheduleEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}

		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));

        RouteSchedule dto = new RouteSchedule();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		
		if (displayFields.stream().anyMatch(displayField -> "dayOfWeek".equals(displayField) || "*".equals(displayField))) {
			dto.dayOfWeek = entity.getDayOfWeek();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "departureTime".equals(displayField) || "*".equals(displayField))) {
			dto.departureTime = entity.getDepartureTime();
		}
		
        return dto;
    }
    
    public java.util.List<RouteSchedule> toDTOList(java.util.List<RouteScheduleEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<RouteSchedule> toDTOList(java.util.List<RouteScheduleEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<RouteSchedule> dtos = null;
    	if (entities != null) {
    		dtos = entities.stream().map(entity -> toDTO(entity, converted)).collect(Collectors.toList());
    	}
    	return dtos;
    }
    
    public java.util.List<RouteSchedule> toDTOList(java.util.Set<RouteScheduleEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<RouteSchedule> toDTOList(java.util.Set<RouteScheduleEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<RouteSchedule> dtos = null;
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
	
	private void treatJsonPath(RouteScheduleEntity entity, JsonPatch jsonPatch) {
		if (!JsonPatch.REMOVE_OPERATION.equals(jsonPatch.getOp())){
			return;
		}
		
		if("id".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setId(null);
		}
		if("dayOfWeek".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setDayOfWeek(null);
		}
		if("departureTime".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setDepartureTime(null);
		}
		if("reservations".equals(jsonPatch.getPath().replace("/", ""))) {
			for (ReservationEntity e : new java.util.ArrayList<>(entity.getReservations())) {
				entity.removeFromReservations(e);
			}
		}
	}
}
