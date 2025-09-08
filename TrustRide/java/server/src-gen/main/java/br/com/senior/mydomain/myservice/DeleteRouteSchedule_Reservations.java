/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="deleteRouteSchedule_Reservations", kind=CommandKind.Delete, requestPrimitive="deleteRouteSchedule_Reservations", responsePrimitive="deleteRouteSchedule_ReservationsResponse")
public interface DeleteRouteSchedule_Reservations extends MessageHandler {
    
    public void deleteRouteSchedule_Reservations(Reservation.Id id);
    
}
