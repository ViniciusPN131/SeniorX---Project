/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="createMergeRouteSchedule_ReservationRouteSchedule", kind=CommandKind.CreateMerge, requestPrimitive="createMergeRouteSchedule_ReservationRouteSchedule", responsePrimitive="createMergeRouteSchedule_ReservationRouteScheduleResponse")
public interface CreateMergeRouteSchedule_ReservationRouteSchedule extends MessageHandler {
    
    public Reservation createMergeRouteSchedule_ReservationRouteSchedule(Reservation toCreateMerge);
    
}
