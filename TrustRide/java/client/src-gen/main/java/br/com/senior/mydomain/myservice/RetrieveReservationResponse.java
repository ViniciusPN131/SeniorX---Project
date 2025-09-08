/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for retrieveReservation
 */
@CommandDescription(name="retrieveReservationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="retrieveReservationResponse")
public interface RetrieveReservationResponse extends MessageHandler {

	void retrieveReservationResponse(Reservation response);
	
	void retrieveReservationResponseError(ErrorPayload error);

}
