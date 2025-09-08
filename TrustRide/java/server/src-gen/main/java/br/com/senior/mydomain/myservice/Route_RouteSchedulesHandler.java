/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import static br.com.senior.SecurityConstants.ENTITY_SECURITY_ACTION_CREATE;
import static br.com.senior.SecurityConstants.ENTITY_SECURITY_ACTION_DELETE;
import static br.com.senior.SecurityConstants.ENTITY_SECURITY_ACTION_UPDATE;
import static br.com.senior.SecurityConstants.ENTITY_SECURITY_ACTION_VIEW;
import static br.com.senior.mydomain.myservice.RouteScheduleEntity.SECURITY_RESOURCE;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;

import br.com.senior.messaging.customspringdata.EntityInfo;

import javax.inject.Inject;
import org.springframework.dao.DataIntegrityViolationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import br.com.senior.platform.translationhub.api.TranslationHubApi;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.Message;
import br.com.senior.messaging.model.HandlerImpl;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.messaging.security.SecureResource;
import br.com.senior.mydomain.myservice.RouteSchedule.PagedResults;

@HandlerImpl(serviceClass = MyServiceConstants.class)
public class Route_RouteSchedulesHandler implements CreateRoute_RouteSchedules, CreateMergeRoute_RouteSchedules, UpdateRoute_RouteSchedules,
		UpdateMergeRoute_RouteSchedules, DeleteRoute_RouteSchedules, RetrieveRoute_RouteSchedules, ListRoute_RouteSchedules {
	
	static final Logger logger = LoggerFactory.getLogger(Route_RouteSchedulesHandler.class);
	
	private static final String ID_FIELD_NAME = Arrays.stream(RouteScheduleEntity.class.getDeclaredFields())
            .filter(field -> field.isAnnotationPresent(javax.persistence.Id.class))
            .map(Field::getName)
            .findFirst()
            .orElseGet(() -> "id");
	
	@Inject
	RouteScheduleCrudService service;
	
	@Inject
	RouteCrudService masterService;
	
	
	@Inject
	RouteScheduleDTOConverter dtoConverter;
	
	@Inject
	TranslationHubApi translationHubApi;
	
	@SecureResource(name=SECURITY_RESOURCE, action=ENTITY_SECURITY_ACTION_CREATE)
	@Transactional
	@Override
	public RouteSchedule createRoute_RouteSchedules(RouteSchedule toCreate) {
		try {
			RouteScheduleEntity entity = dtoConverter.toEntity(toCreate);
			entity.setRoute(getParentEntity());
			return dtoConverter.toDTO(service.createRouteSchedule(entity));
		} catch (ServiceException e) {
			logger.error(e.getMessage(), e);
			throw e;
		}catch (IllegalArgumentException e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_illegalArgument", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_internalError", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		}
	}
	
	@SecureResource(name=SECURITY_RESOURCE, action=ENTITY_SECURITY_ACTION_CREATE)
	@Transactional
	@Override
	public RouteSchedule createMergeRoute_RouteSchedules(RouteSchedule toCreateMerge) {
		try {
			RouteScheduleEntity entity = dtoConverter.toEntity(toCreateMerge);
			entity.setRoute(getParentEntity());
			return dtoConverter.toDTO(service.createRouteSchedule(entity));
		} catch (ServiceException e) {
			logger.error(e.getMessage(), e);
			throw e;
		}catch (IllegalArgumentException e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_illegalArgument", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_internalError", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		}
	}
	
	@SecureResource(name=SECURITY_RESOURCE, action=ENTITY_SECURITY_ACTION_UPDATE)
	@Transactional
	@Override
	public RouteSchedule updateRoute_RouteSchedules(RouteSchedule toUpdate) {
		try {
			RouteScheduleEntity entity = service.retrieveRouteSchedule(new RouteSchedule.Id(toUpdate.id));
			RouteEntity masterEntity = getParentEntity();
			if (entity == null || entity.getRoute() == null || !entity.getRoute().getId().equals(masterEntity.getId())) {
				throw new ServiceException(ErrorCategory.OBJECT_NOT_FOUND, translationHubApi.getMessage("my_domain.my_service.routeSchedule_notFound", "Route.routeSchedules not found with id " + toUpdate.id));
			}
			dtoConverter.updateEntity(entity, toUpdate);
			entity.setRoute(masterEntity);
			return dtoConverter.toDTO(service.updateRouteSchedule(entity));
		} catch (ServiceException e) {
			logger.error(e.getMessage(), e);
			throw e;
		}catch (IllegalArgumentException e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_illegalArgument", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_internalError", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		}
	}
	
	@SecureResource(name=SECURITY_RESOURCE, action=ENTITY_SECURITY_ACTION_UPDATE)
	@Transactional
	@Override
	public RouteSchedule updateMergeRoute_RouteSchedules(RouteSchedule toUpdateMerge) {
		try {
			//The entity id is required and need to be validated accordly.
			if (toUpdateMerge.id == null) {
				throw new IllegalArgumentException("RouteSchedules.id is required");
			}
			
			RouteScheduleEntity entity = service.retrieveRouteSchedule(new RouteSchedule.Id(toUpdateMerge.id));
			RouteEntity masterEntity = getParentEntity();
			if (entity == null || entity.getRoute() == null || !entity.getRoute().getId().equals(masterEntity.getId())) {
				throw new ServiceException(ErrorCategory.OBJECT_NOT_FOUND, translationHubApi.getMessage("my_domain.my_service.routeSchedule_notFound", "Route.routeSchedules not found with id " + toUpdateMerge.id));
			}
			dtoConverter.mergeEntity(entity, toUpdateMerge);
			return dtoConverter.toDTO(service.updateRouteSchedule(entity));
		} catch (ServiceException e) {
			logger.error(e.getMessage(), e);
			throw e;
		}catch (IllegalArgumentException e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_illegalArgument", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_internalError", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		}
	}
	
	@SecureResource(name=SECURITY_RESOURCE, action=ENTITY_SECURITY_ACTION_DELETE)
	@Transactional
	@Override
	public void deleteRoute_RouteSchedules(RouteSchedule.Id id) {
		try {
			RouteScheduleEntity entity = service.retrieveRouteSchedule(id);
			RouteEntity masterEntity = getParentEntity();
			if (entity == null || entity.getRoute() == null || !entity.getRoute().getId().equals(masterEntity.getId())) {
				throw new ServiceException(ErrorCategory.OBJECT_NOT_FOUND, translationHubApi.getMessage("my_domain.my_service.routeSchedule_notFound", "Route.routeSchedules not found with id " + id));
			}
			service.deleteRouteSchedule(id);
		} catch (org.hibernate.exception.ConstraintViolationException ex) {
			throw new ServiceException(ErrorCategory.CONFLICT, translationHubApi.getMessage("my_domain.my_service.routeSchedule_constraintViolation", "Constraint Violation " + ex.getClass().getSimpleName()), ex);
		} catch(DataIntegrityViolationException ex) {
			throw new ServiceException(ErrorCategory.CONFLICT, translationHubApi.getMessage("my_domain.my_service.routeSchedule_dataIntegrityViolation", "Data integrity violation to Update RouteSchedule. Error: "
				+ ex.getMessage()), ex);
		} catch (ServiceException e) {
			logger.error(e.getMessage(), e);
			throw e;
		} catch (IllegalArgumentException e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_illegalArgument", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_internalError", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		}
	}
	
	@SecureResource(name=SECURITY_RESOURCE, action=ENTITY_SECURITY_ACTION_VIEW)
	@Transactional(readOnly = true)
	@Override
	public RouteSchedule retrieveRoute_RouteSchedules(RouteSchedule.GetRequest request) {
		try {
			RouteScheduleEntity entity = service.retrieveRouteSchedule(new RouteSchedule.Id(request.id));
			RouteEntity masterEntity = getParentEntity();
			if (entity.getRoute() == null || !entity.getRoute().getId().equals(masterEntity.getId())) {
				entity = null;
			}
			List<String> displayFields = request.displayFields == null ? getDefaultDisplayFields() : request.displayFields;
			return dtoConverter.toDTO(entity, displayFields);
		} catch (ServiceException e) {
			logger.error(e.getMessage(), e);
			throw e;
		}catch (IllegalArgumentException e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_illegalArgument", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_internalError", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		}
	}
	@SecureResource(name=SECURITY_RESOURCE, action=ENTITY_SECURITY_ACTION_VIEW)
	@Transactional(readOnly = true)
	@Override
	public PagedResults listRoute_RouteSchedules(RouteSchedule.PageRequest pageRequest) {
		try {
			int skip = pageRequest.offset != null ? pageRequest.offset.intValue() : 0;
			int top = pageRequest.size != null ? pageRequest.size.intValue() : 0;
			String orderBy = pageRequest.orderBy == null ? ID_FIELD_NAME + " asc" : pageRequest.orderBy;
			String filter = pageRequest.filter != null ? String.format("(%s)", pageRequest.filter) : null;
			EntityInfo parentEntityInfo = new EntityInfo(RouteEntity.class, java.util.UUID.fromString(getParentId().id), "routeSchedules");
			Page<RouteScheduleEntity> pages = service.listRouteSchedulePageable(skip, top, orderBy, filter, parentEntityInfo);
			List<RouteScheduleEntity> entities = pages.getContent();
			List<String> displayFields = pageRequest.displayFields == null ? getDefaultDisplayFields() : pageRequest.displayFields;
			List<RouteSchedule> dtos = entities != null ? entities.stream().map(e -> dtoConverter.toDTO(e, displayFields)).collect(Collectors.toList()) : null;
			return new PagedResults(dtos, Long.valueOf(pages.getTotalPages()), Long.valueOf(pages.getTotalElements()));
		} catch (ServiceException e) {
			logger.error(e.getMessage(), e);
			throw e;
		}catch (IllegalArgumentException e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_illegalArgument", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new ServiceException(ErrorCategory.INTERNAL_ERROR, translationHubApi.getMessage("my_domain.my_service.routeSchedule_internalError", "An internal error occurred: "
				+ e.getClass().getSimpleName() + ". Please check the request parameters and try again."), e);
		}
	}
	
	
	public static List<String> getDefaultDisplayFields(){
		List<String> displayFields = new ArrayList<String>();
		displayFields.add("*");
		return displayFields;
	}
	
	private String getParentIdHeader() {
		Message message = getMessage();
		return message.containsHeader(Message.ENTITY_PARENT_ID_HEADER) ? message.getHeader(Message.ENTITY_PARENT_ID_HEADER).toString() : null;
	}
	
	private Route.Id getParentId() {
		String parentId = getParentIdHeader();
		if (parentId == null) {
			throw new IllegalArgumentException("Header '" + Message.ENTITY_PARENT_ID_HEADER + "' is required");
		}
		return new Route.Id(java.util.UUID.fromString(parentId).toString());
	}
	
	private RouteEntity getParentEntity() {
		Route.Id parentId = getParentId();
		RouteEntity entity = masterService.retrieveRoute(parentId);
		if (entity == null) {
			throw new ServiceException(ErrorCategory.OBJECT_NOT_FOUND, translationHubApi.getMessage("my_domain.my_service.route_notFound", "Route not found with id " + parentId.id));
		}
		return entity;
	}
}
