/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="updateMergeRouteSchedule_ReservationRouteSchedule", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeRouteSchedule_ReservationRouteSchedule", responsePrimitive="updateMergeRouteSchedule_ReservationRouteScheduleResponse")
public interface UpdateMergeRouteSchedule_ReservationRouteSchedule extends MessageHandler {
    
    public Reservation updateMergeRouteSchedule_ReservationRouteSchedule(Reservation toUpdateMerge);
    
}
