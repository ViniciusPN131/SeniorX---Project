/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the Reservation entity.
 */
@CommandDescription(name="updateMergeReservation", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeReservation", responsePrimitive="updateMergeReservationResponse")
public interface UpdateMergeReservation extends MessageHandler {
    
    public Reservation updateMergeReservation(Reservation toUpdateMerge);
    
}
