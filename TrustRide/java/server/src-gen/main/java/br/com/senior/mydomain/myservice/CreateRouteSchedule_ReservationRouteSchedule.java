/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="createRouteSchedule_ReservationRouteSchedule", kind=CommandKind.Create, requestPrimitive="createRouteSchedule_ReservationRouteSchedule", responsePrimitive="createRouteSchedule_ReservationRouteScheduleResponse")
public interface CreateRouteSchedule_ReservationRouteSchedule extends MessageHandler {
    
    public Reservation createRouteSchedule_ReservationRouteSchedule(Reservation toCreate);
    
}
