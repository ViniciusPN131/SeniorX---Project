/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createBulkReservation
 */
@CommandDescription(name="createBulkReservationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createBulkReservationResponse")
public interface CreateBulkReservationResponse extends MessageHandler {

	void createBulkReservationResponse(CreateBulkReservationOutput response);
	
	void createBulkReservationResponseError(ErrorPayload error);

}
