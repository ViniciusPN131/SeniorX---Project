/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="listRouteSchedule_ReservationRouteSchedule", kind=CommandKind.List, requestPrimitive="listRouteSchedule_ReservationRouteSchedule", responsePrimitive="listRouteSchedule_ReservationRouteScheduleResponse")
public interface ListRouteSchedule_ReservationRouteSchedule extends MessageHandler {
    
    public Reservation.PagedResults listRouteSchedule_ReservationRouteSchedule(Reservation.PageRequest pageRequest);
    
}
