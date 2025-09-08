/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="listRouteSchedule_Reservations", kind=CommandKind.List, requestPrimitive="listRouteSchedule_Reservations", responsePrimitive="listRouteSchedule_ReservationsResponse")
public interface ListRouteSchedule_Reservations extends MessageHandler {
    
    public Reservation.PagedResults listRouteSchedule_Reservations(Reservation.PageRequest pageRequest);
    
}
