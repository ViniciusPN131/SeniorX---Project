/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import java.util.List;
import br.com.senior.mydomain.myservice.Reservation.Id;
import br.com.senior.messaging.customspringdata.EntityInfo;
import br.com.senior.springbatchintegration.importer.CrudService;
import br.com.senior.messaging.customspringdata.CustomOrder;
import java.util.Set;
import br.com.senior.messaging.customspringdata.Join;
import org.springframework.data.domain.Page;

public interface ReservationCrudService extends CrudService<ReservationEntity> {
	
	public ReservationEntity createReservation(ReservationEntity toCreate);
	
	@Deprecated
	public ReservationEntity createMergeReservation(ReservationEntity toCreateMerge);
	
	public ReservationEntity updateReservation(ReservationEntity toUpdate);
	
	@Deprecated
	public ReservationEntity updateMergeReservation(ReservationEntity toUpdateMerge);
	
	public void deleteReservation(Id id);
	
	public void deleteReservationByRouteSchedule(RouteScheduleEntity routeSchedule);
	
	public ReservationEntity retrieveReservation(Id id);
	
	@Deprecated
	public List<ReservationEntity> listReservation(int skip, int top);
	
	public Page<ReservationEntity> listReservationPageable(int skip, int top);
	
	public Page<ReservationEntity> listReservationPageable(int skip, int top, String orderBy);
	
	public Page<ReservationEntity> listReservationPageable(int skip, int top, String orderBy, String filter);
	
	public Page<ReservationEntity> listReservationPageable(int skip, int top, String orderBy, String filter, EntityInfo parentEntity);
	
	public Page<ReservationEntity> listReservationPageable(int skip, int top, String orderBy, String filter, String parentId);
	
	public void createBulkReservation(List<ReservationEntity> entities);

	public ReservationBaseRepository getRepository();
	
	public void validateFilterColumns(Set<String> columns, List<Join> joinFields, String lastPath);
	
	public void validateCustomOrders(List<CustomOrder> customOrders);
	
}
