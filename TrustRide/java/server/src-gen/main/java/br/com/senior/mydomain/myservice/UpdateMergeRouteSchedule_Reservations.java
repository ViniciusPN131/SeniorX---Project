/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="updateMergeRouteSchedule_Reservations", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeRouteSchedule_Reservations", responsePrimitive="updateMergeRouteSchedule_ReservationsResponse")
public interface UpdateMergeRouteSchedule_Reservations extends MessageHandler {
    
    public Reservation updateMergeRouteSchedule_Reservations(Reservation toUpdateMerge);
    
}
