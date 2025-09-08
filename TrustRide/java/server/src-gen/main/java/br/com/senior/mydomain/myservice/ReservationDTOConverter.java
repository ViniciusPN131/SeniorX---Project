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

@Component("my_domain.my_service.ReservationDTOConverter")
@Lazy
public class ReservationDTOConverter {
	
	static final Logger logger = LoggerFactory.getLogger(ReservationDTOConverter.class);
	
	private RouteScheduleDTOConverter routeScheduleDTOConverter;
	private AppUserDTOConverter appUserDTOConverter;
	private AddressDTOConverter addressDTOConverter;
	
	@Inject
	public void setRouteScheduleDTOConverter(RouteScheduleDTOConverter routeScheduleDTOConverter) {
		this.routeScheduleDTOConverter = routeScheduleDTOConverter;
	}
	
	@Inject
	public void setAppUserDTOConverter(AppUserDTOConverter appUserDTOConverter) {
		this.appUserDTOConverter = appUserDTOConverter;
	}
	
	@Inject
	public void setAddressDTOConverter(AddressDTOConverter addressDTOConverter) {
		this.addressDTOConverter = addressDTOConverter;
	}
	
	public ReservationEntity toEntity(Reservation dto, boolean createMethod) {
		ReservationEntity ret = toEntity(dto, new HashMap<>());
		if(createMethod){
			ret.defineAsNewEntity();
		}
		return ret;
	}

	public ReservationEntity toEntity(Reservation dto) {
		return toEntity(dto, new HashMap<>());
	}
	
	ReservationEntity toEntity(Reservation dto, java.util.Map<Object, Object> converted) {
		if (dto == null) {
			return null;
		}
		ReservationEntity entity = (ReservationEntity) converted.get(dto);
		if (entity != null) {
			return entity;
		}
		entity = new ReservationEntity();
		converted.put(dto, entity);
		return mergeEntity(entity, dto, converted);
	}
	
	public ReservationEntity mergeEntity(ReservationEntity entity, Reservation dto) {
		return mergeEntity(entity, dto, new HashMap<>());
	}
	
	ReservationEntity mergeEntity(ReservationEntity entity, Reservation dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.routeSchedule != null) {
			entity.setRouteSchedule(routeScheduleDTOConverter.toEntity(dto.routeSchedule, converted));
		}
		
		if (dto.passenger != null) {
			entity.setPassenger(appUserDTOConverter.toEntity(dto.passenger, converted));
		}
		
		if (dto.status != null) {
			entity.setStatus(dto.status);
		}
		if (dto.pickupPoint != null) {
			entity.setPickupPoint(addressDTOConverter.toEntity(dto.pickupPoint, converted));
		}
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		
        for (JsonPatch jsonPatch : dto.getJsonPatches()) {
            treatJsonPath(entity, jsonPatch);
        }
		
		return entity;
	}
	
	public ReservationEntity updateEntity(ReservationEntity entity, Reservation dto) {
		return updateEntity(entity, dto, new HashMap<>());
	}

	ReservationEntity updateEntity(ReservationEntity entity, Reservation dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.routeSchedule != null) {
			entity.setRouteSchedule(routeScheduleDTOConverter.toEntity(dto.routeSchedule, converted));
		}
		
		entity.setPassenger(appUserDTOConverter.toEntity(dto.passenger, converted));
		
		entity.setStatus(dto.status);
		entity.setPickupPoint(addressDTOConverter.toEntity(dto.pickupPoint, converted));
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		return entity;
	}
	
	public java.util.List<ReservationEntity> toEntityList(java.util.List<Reservation> dtos) {
		return toEntityList(dtos, new HashMap<>());
	}
	
	java.util.List<ReservationEntity> toEntityList(java.util.List<Reservation> dtos, java.util.Map<Object, Object> converted) {
		java.util.List<ReservationEntity> entities = null;
		if (dtos != null) {
			entities = dtos.stream().map(dto -> toEntity(dto, converted)).collect(Collectors.toList());
		}	
		return entities;
	}
	
	public Reservation toDTO(ReservationEntity entity) {
		return toDTO(entity, new HashMap<>());
	}
	
	Reservation toDTO(ReservationEntity entity, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		Reservation dto = (Reservation) converted.get(entity);
		if (dto != null) {
			return dto;
		}
        dto = new Reservation();
        converted.put(entity, dto);

		dto.id = entity.getId() != null ? entity.getId().toString() : null;
		dto.routeSchedule = routeScheduleDTOConverter.toDTO(entity.getRouteSchedule(), converted);
		dto.passenger = appUserDTOConverter.toDTO(entity.getPassenger(), converted);
		dto.status = entity.getStatus();
		dto.pickupPoint = addressDTOConverter.toDTO(entity.getPickupPoint(), converted);
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
	
	public Reservation toDTO(ReservationEntity entity, List<String> displayFields) {
		return toDTO(entity, displayFields, new HashMap<>());
	}
	
	Reservation toDTO(ReservationEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}
		
		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));
		
        Reservation dto = new Reservation();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		List<String> routeScheduleDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("routeSchedule.")).map(f -> f.substring("routeSchedule.".length() + f.indexOf("routeSchedule.")).trim()).collect(Collectors.toList());
		if (!routeScheduleDisplayFields.isEmpty()) {
			dto.routeSchedule = routeScheduleDTOConverter.toDTO(entity.getRouteSchedule(), routeScheduleDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		List<String> passengerDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("passenger.")).map(f -> f.substring("passenger.".length() + f.indexOf("passenger.")).trim()).collect(Collectors.toList());
		if (!passengerDisplayFields.isEmpty()) {
			dto.passenger = appUserDTOConverter.toDTO(entity.getPassenger(), passengerDisplayFields, new java.util.HashMap<Object, Object>());
		}
		
		if (displayFields.stream().anyMatch(displayField -> "status".equals(displayField) || "*".equals(displayField))) {
			dto.status = entity.getStatus();
		}
		
		List<String> pickupPointDisplayFields = displayFields.stream()
						.filter(displayField -> displayField.trim().startsWith("pickupPoint.")).map(f -> f.substring("pickupPoint.".length() + f.indexOf("pickupPoint.")).trim()).collect(Collectors.toList());
		if (!pickupPointDisplayFields.isEmpty()) {
			dto.pickupPoint = addressDTOConverter.toDTO(entity.getPickupPoint(), pickupPointDisplayFields, new java.util.HashMap<Object, Object>());
		}
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
    
    Reservation toDTOforRelation(ReservationEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}

		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));

        Reservation dto = new Reservation();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		
		
		if (displayFields.stream().anyMatch(displayField -> "status".equals(displayField) || "*".equals(displayField))) {
			dto.status = entity.getStatus();
		}
		
        return dto;
    }
    
    public java.util.List<Reservation> toDTOList(java.util.List<ReservationEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<Reservation> toDTOList(java.util.List<ReservationEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<Reservation> dtos = null;
    	if (entities != null) {
    		dtos = entities.stream().map(entity -> toDTO(entity, converted)).collect(Collectors.toList());
    	}
    	return dtos;
    }
    
    public java.util.List<Reservation> toDTOList(java.util.Set<ReservationEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<Reservation> toDTOList(java.util.Set<ReservationEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<Reservation> dtos = null;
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
	
	private void treatJsonPath(ReservationEntity entity, JsonPatch jsonPatch) {
		if (!JsonPatch.REMOVE_OPERATION.equals(jsonPatch.getOp())){
			return;
		}
		
		if("id".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setId(null);
		}
		if("passenger".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setPassenger(null);
		}
		if("status".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setStatus(null);
		}
		if("pickupPoint".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setPickupPoint(null);
		}
	}
}
