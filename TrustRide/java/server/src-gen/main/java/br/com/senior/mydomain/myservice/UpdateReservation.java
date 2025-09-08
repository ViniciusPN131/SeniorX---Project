/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the Reservation entity.
 */
@CommandDescription(name="updateReservation", kind=CommandKind.Update, requestPrimitive="updateReservation", responsePrimitive="updateReservationResponse")
public interface UpdateReservation extends MessageHandler {
    
    public Reservation updateReservation(Reservation toUpdate);
    
}
