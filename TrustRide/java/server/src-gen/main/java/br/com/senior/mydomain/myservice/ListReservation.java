/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the Reservation entity.
 */
@CommandDescription(name="listReservation", kind=CommandKind.List, requestPrimitive="listReservation", responsePrimitive="listReservationResponse")
public interface ListReservation extends MessageHandler {
    
    public Reservation.PagedResults listReservation(Reservation.PageRequest pageRequest);
    
}
