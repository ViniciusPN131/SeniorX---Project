/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the Reservation entity.
 */
@CommandDescription(name="createReservation", kind=CommandKind.Create, requestPrimitive="createReservation", responsePrimitive="createReservationResponse")
public interface CreateReservation extends MessageHandler {
    
    public Reservation createReservation(Reservation toCreate);
    
}
