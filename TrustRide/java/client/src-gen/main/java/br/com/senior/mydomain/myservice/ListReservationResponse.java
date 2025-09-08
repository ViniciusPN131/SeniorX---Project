/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listReservation
 */
@CommandDescription(name="listReservationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listReservationResponse")
public interface ListReservationResponse extends MessageHandler {

	void listReservationResponse(Reservation.PagedResults response);
	
	void listReservationResponseError(ErrorPayload error);

}
