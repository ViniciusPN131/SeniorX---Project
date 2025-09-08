/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the routeSchedule attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="retrieveRouteSchedule_ReservationRouteSchedule", kind=CommandKind.Retrieve, requestPrimitive="retrieveRouteSchedule_ReservationRouteSchedule", responsePrimitive="retrieveRouteSchedule_ReservationRouteScheduleResponse")
public interface RetrieveRouteSchedule_ReservationRouteSchedule extends MessageHandler {
    
    public Reservation retrieveRouteSchedule_ReservationRouteSchedule(Reservation.GetRequest id);
    
}
