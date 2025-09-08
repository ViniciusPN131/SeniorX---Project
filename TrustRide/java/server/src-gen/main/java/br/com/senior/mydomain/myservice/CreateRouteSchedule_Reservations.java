/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="createRouteSchedule_Reservations", kind=CommandKind.Create, requestPrimitive="createRouteSchedule_Reservations", responsePrimitive="createRouteSchedule_ReservationsResponse")
public interface CreateRouteSchedule_Reservations extends MessageHandler {
    
    public Reservation createRouteSchedule_Reservations(Reservation toCreate);
    
}
