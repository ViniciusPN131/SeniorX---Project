/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="createMergeRouteSchedule_Reservations", kind=CommandKind.CreateMerge, requestPrimitive="createMergeRouteSchedule_Reservations", responsePrimitive="createMergeRouteSchedule_ReservationsResponse")
public interface CreateMergeRouteSchedule_Reservations extends MessageHandler {
    
    public Reservation createMergeRouteSchedule_Reservations(Reservation toCreateMerge);
    
}
