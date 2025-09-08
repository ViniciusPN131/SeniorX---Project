/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeReservation
 */
@CommandDescription(name="updateMergeReservationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeReservationResponse")
public interface UpdateMergeReservationResponse extends MessageHandler {

	void updateMergeReservationResponse(Reservation response);
	
	void updateMergeReservationResponseError(ErrorPayload error);

}
