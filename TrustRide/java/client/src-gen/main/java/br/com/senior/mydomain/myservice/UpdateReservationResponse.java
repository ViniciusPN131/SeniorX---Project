/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateReservation
 */
@CommandDescription(name="updateReservationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateReservationResponse")
public interface UpdateReservationResponse extends MessageHandler {

	void updateReservationResponse(Reservation response);
	
	void updateReservationResponseError(ErrorPayload error);

}
