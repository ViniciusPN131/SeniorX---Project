/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the Reservation entity.
 */
@CommandDescription(name="deleteReservation", kind=CommandKind.Delete, requestPrimitive="deleteReservation", responsePrimitive="deleteReservationResponse")
public interface DeleteReservation extends MessageHandler {
    
    public void deleteReservation(Reservation.Id id);
    
}
