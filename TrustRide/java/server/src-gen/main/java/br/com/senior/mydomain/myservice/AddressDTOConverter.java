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
import javax.persistence.Id;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Lazy;

@Component("my_domain.my_service.AddressDTOConverter")
@Lazy
public class AddressDTOConverter {
	
	static final Logger logger = LoggerFactory.getLogger(AddressDTOConverter.class);
	
	
	public AddressEntity toEntity(Address dto, boolean createMethod) {
		AddressEntity ret = toEntity(dto, new HashMap<>());
		if(createMethod){
			ret.defineAsNewEntity();
		}
		return ret;
	}

	public AddressEntity toEntity(Address dto) {
		return toEntity(dto, new HashMap<>());
	}
	
	AddressEntity toEntity(Address dto, java.util.Map<Object, Object> converted) {
		if (dto == null) {
			return null;
		}
		AddressEntity entity = (AddressEntity) converted.get(dto);
		if (entity != null) {
			return entity;
		}
		entity = new AddressEntity();
		converted.put(dto, entity);
		return mergeEntity(entity, dto, converted);
	}
	
	public AddressEntity mergeEntity(AddressEntity entity, Address dto) {
		return mergeEntity(entity, dto, new HashMap<>());
	}
	
	AddressEntity mergeEntity(AddressEntity entity, Address dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		if (dto.street != null) {
			entity.setStreet(dto.street);
		}
		if (dto.number != null) {
			entity.setNumber(dto.number);
		}
		if (dto.complement != null) {
			entity.setComplement(dto.complement);
		}
		if (dto.neighborhood != null) {
			entity.setNeighborhood(dto.neighborhood);
		}
		if (dto.city != null) {
			entity.setCity(dto.city);
		}
		if (dto.state != null) {
			entity.setState(dto.state);
		}
		if (dto.country != null) {
			entity.setCountry(dto.country);
		}
		if (dto.zipCode != null) {
			entity.setZipCode(dto.zipCode);
		}
		if (dto.latitude != null) {
			entity.setLatitude(dto.latitude);
		}
		if (dto.longitude != null) {
			entity.setLongitude(dto.longitude);
		}
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		
        for (JsonPatch jsonPatch : dto.getJsonPatches()) {
            treatJsonPath(entity, jsonPatch);
        }
		
		return entity;
	}
	
	public AddressEntity updateEntity(AddressEntity entity, Address dto) {
		return updateEntity(entity, dto, new HashMap<>());
	}

	AddressEntity updateEntity(AddressEntity entity, Address dto, java.util.Map<Object, Object> converted) {
		if (dto.id != null) {
			entity.setId(java.util.UUID.fromString(dto.id));
		}
		entity.setStreet(dto.street);
		entity.setNumber(dto.number);
		entity.setComplement(dto.complement);
		entity.setNeighborhood(dto.neighborhood);
		entity.setCity(dto.city);
		entity.setState(dto.state);
		entity.setCountry(dto.country);
		entity.setZipCode(dto.zipCode);
		entity.setLatitude(dto.latitude);
		entity.setLongitude(dto.longitude);
		for (Map.Entry<String, Object> entry : dto.getCustom().entrySet()) {
			entity.setCustom(entry.getKey(), entry.getValue());
		}
		return entity;
	}
	
	public java.util.List<AddressEntity> toEntityList(java.util.List<Address> dtos) {
		return toEntityList(dtos, new HashMap<>());
	}
	
	java.util.List<AddressEntity> toEntityList(java.util.List<Address> dtos, java.util.Map<Object, Object> converted) {
		java.util.List<AddressEntity> entities = null;
		if (dtos != null) {
			entities = dtos.stream().map(dto -> toEntity(dto, converted)).collect(Collectors.toList());
		}	
		return entities;
	}
	
	public Address toDTO(AddressEntity entity) {
		return toDTO(entity, new HashMap<>());
	}
	
	Address toDTO(AddressEntity entity, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		Address dto = (Address) converted.get(entity);
		if (dto != null) {
			return dto;
		}
        dto = new Address();
        converted.put(entity, dto);

		dto.id = entity.getId() != null ? entity.getId().toString() : null;
		dto.street = entity.getStreet();
		dto.number = entity.getNumber();
		dto.complement = entity.getComplement();
		dto.neighborhood = entity.getNeighborhood();
		dto.city = entity.getCity();
		dto.state = entity.getState();
		dto.country = entity.getCountry();
		dto.zipCode = entity.getZipCode();
		dto.latitude = entity.getLatitude();
		dto.longitude = entity.getLongitude();
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
	
	public Address toDTO(AddressEntity entity, List<String> displayFields) {
		return toDTO(entity, displayFields, new HashMap<>());
	}
	
	Address toDTO(AddressEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}
		
		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));
		
        Address dto = new Address();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		if (displayFields.stream().anyMatch(displayField -> "street".equals(displayField) || "*".equals(displayField))) {
			dto.street = entity.getStreet();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "number".equals(displayField) || "*".equals(displayField))) {
			dto.number = entity.getNumber();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "complement".equals(displayField) || "*".equals(displayField))) {
			dto.complement = entity.getComplement();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "neighborhood".equals(displayField) || "*".equals(displayField))) {
			dto.neighborhood = entity.getNeighborhood();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "city".equals(displayField) || "*".equals(displayField))) {
			dto.city = entity.getCity();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "state".equals(displayField) || "*".equals(displayField))) {
			dto.state = entity.getState();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "country".equals(displayField) || "*".equals(displayField))) {
			dto.country = entity.getCountry();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "zipCode".equals(displayField) || "*".equals(displayField))) {
			dto.zipCode = entity.getZipCode();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "latitude".equals(displayField) || "*".equals(displayField))) {
			dto.latitude = entity.getLatitude();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "longitude".equals(displayField) || "*".equals(displayField))) {
			dto.longitude = entity.getLongitude();
		}
		for(String customField : entity.getCustomFields()) {
			dto.setCustom(customField, entity.getCustom(customField));
		}
        return dto;
    }
    
    Address toDTOforRelation(AddressEntity entity, List<String> displayFields, java.util.Map<Object, Object> converted) {
		if (entity == null) {
			return null;
		}
		if (displayFields == null) {
			return toDTO(entity, converted);
		}

		Set<Field> ids = findFields(entity.getClass(), Id.class);
		displayFields.addAll(ids.stream().map(field -> field.getName()).collect(Collectors.toList()));

        Address dto = new Address();
		if (displayFields.stream().anyMatch(displayField -> "id".equals(displayField) || "*".equals(displayField))) {
			dto.id = entity.getId() != null ? entity.getId().toString() : null;
		}
		
		if (displayFields.stream().anyMatch(displayField -> "street".equals(displayField) || "*".equals(displayField))) {
			dto.street = entity.getStreet();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "number".equals(displayField) || "*".equals(displayField))) {
			dto.number = entity.getNumber();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "complement".equals(displayField) || "*".equals(displayField))) {
			dto.complement = entity.getComplement();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "neighborhood".equals(displayField) || "*".equals(displayField))) {
			dto.neighborhood = entity.getNeighborhood();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "city".equals(displayField) || "*".equals(displayField))) {
			dto.city = entity.getCity();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "state".equals(displayField) || "*".equals(displayField))) {
			dto.state = entity.getState();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "country".equals(displayField) || "*".equals(displayField))) {
			dto.country = entity.getCountry();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "zipCode".equals(displayField) || "*".equals(displayField))) {
			dto.zipCode = entity.getZipCode();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "latitude".equals(displayField) || "*".equals(displayField))) {
			dto.latitude = entity.getLatitude();
		}
		
		if (displayFields.stream().anyMatch(displayField -> "longitude".equals(displayField) || "*".equals(displayField))) {
			dto.longitude = entity.getLongitude();
		}
        return dto;
    }
    
    public java.util.List<Address> toDTOList(java.util.List<AddressEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<Address> toDTOList(java.util.List<AddressEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<Address> dtos = null;
    	if (entities != null) {
    		dtos = entities.stream().map(entity -> toDTO(entity, converted)).collect(Collectors.toList());
    	}
    	return dtos;
    }
    
    public java.util.List<Address> toDTOList(java.util.Set<AddressEntity> entities) {
    	return toDTOList(entities, new HashMap<>());
    }
    
    java.util.List<Address> toDTOList(java.util.Set<AddressEntity> entities, java.util.Map<Object, Object> converted) {
    	java.util.List<Address> dtos = null;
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
	
	private void treatJsonPath(AddressEntity entity, JsonPatch jsonPatch) {
		if (!JsonPatch.REMOVE_OPERATION.equals(jsonPatch.getOp())){
			return;
		}
		
		if("id".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setId(null);
		}
		if("street".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setStreet(null);
		}
		if("number".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setNumber(null);
		}
		if("complement".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setComplement(null);
		}
		if("neighborhood".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setNeighborhood(null);
		}
		if("city".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setCity(null);
		}
		if("state".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setState(null);
		}
		if("country".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setCountry(null);
		}
		if("zipCode".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setZipCode(null);
		}
		if("latitude".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setLatitude(null);
		}
		if("longitude".equals(jsonPatch.getPath().replace("/", ""))) {
			entity.setLongitude(null);
		}
	}
}
