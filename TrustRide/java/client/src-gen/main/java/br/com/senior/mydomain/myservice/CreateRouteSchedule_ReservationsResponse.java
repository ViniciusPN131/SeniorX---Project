/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createRouteSchedule_Reservations
 */
@CommandDescription(name="createRouteSchedule_ReservationsResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createRouteSchedule_ReservationsResponse")
public interface CreateRouteSchedule_ReservationsResponse extends MessageHandler {

	void createRouteSchedule_ReservationsResponse(Reservation response);
	
	void createRouteSchedule_ReservationsResponseError(ErrorPayload error);

}
