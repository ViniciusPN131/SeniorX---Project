/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="deleteRouteSchedule_ReservationRouteSchedule", kind=CommandKind.Delete, requestPrimitive="deleteRouteSchedule_ReservationRouteSchedule", responsePrimitive="deleteRouteSchedule_ReservationRouteScheduleResponse")
public interface DeleteRouteSchedule_ReservationRouteSchedule extends MessageHandler {
    
    public void deleteRouteSchedule_ReservationRouteSchedule(Reservation.Id id);
    
}
