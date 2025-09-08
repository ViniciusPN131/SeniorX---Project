/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the Reservation entity.
 */
@CommandDescription(name="retrieveReservation", kind=CommandKind.Retrieve, requestPrimitive="retrieveReservation", responsePrimitive="retrieveReservationResponse")
public interface RetrieveReservation extends MessageHandler {
    
    public Reservation retrieveReservation(Reservation.GetRequest id);
    
}
