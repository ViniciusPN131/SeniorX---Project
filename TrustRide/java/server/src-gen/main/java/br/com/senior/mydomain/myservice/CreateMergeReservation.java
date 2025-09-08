/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the Reservation entity.
 */
@CommandDescription(name="createMergeReservation", kind=CommandKind.CreateMerge, requestPrimitive="createMergeReservation", responsePrimitive="createMergeReservationResponse")
public interface CreateMergeReservation extends MessageHandler {
    
    public Reservation createMergeReservation(Reservation toCreateMerge);
    
}
