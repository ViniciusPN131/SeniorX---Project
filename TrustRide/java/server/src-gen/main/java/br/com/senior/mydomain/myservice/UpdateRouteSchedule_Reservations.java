/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="updateRouteSchedule_Reservations", kind=CommandKind.Update, requestPrimitive="updateRouteSchedule_Reservations", responsePrimitive="updateRouteSchedule_ReservationsResponse")
public interface UpdateRouteSchedule_Reservations extends MessageHandler {
    
    public Reservation updateRouteSchedule_Reservations(Reservation toUpdate);
    
}
