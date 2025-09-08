/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="updateRouteSchedule_ReservationRouteSchedule", kind=CommandKind.Update, requestPrimitive="updateRouteSchedule_ReservationRouteSchedule", responsePrimitive="updateRouteSchedule_ReservationRouteScheduleResponse")
public interface UpdateRouteSchedule_ReservationRouteSchedule extends MessageHandler {
    
    public Reservation updateRouteSchedule_ReservationRouteSchedule(Reservation toUpdate);
    
}
