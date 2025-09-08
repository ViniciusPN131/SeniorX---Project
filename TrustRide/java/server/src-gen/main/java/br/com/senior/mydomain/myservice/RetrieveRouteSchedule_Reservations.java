/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the reservations attribute of routeSchedule entity.\nThis primitive requires the header 'entity_parent_id' with id of parent routeSchedule entity.
 */
@CommandDescription(name="retrieveRouteSchedule_Reservations", kind=CommandKind.Retrieve, requestPrimitive="retrieveRouteSchedule_Reservations", responsePrimitive="retrieveRouteSchedule_ReservationsResponse")
public interface RetrieveRouteSchedule_Reservations extends MessageHandler {
    
    public Reservation retrieveRouteSchedule_Reservations(Reservation.GetRequest id);
    
}
