/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for retrieveRouteSchedule_Reservations
 */
@CommandDescription(name="retrieveRouteSchedule_ReservationsResponse", kind=CommandKind.ResponseCommand, requestPrimitive="retrieveRouteSchedule_ReservationsResponse")
public interface RetrieveRouteSchedule_ReservationsResponse extends MessageHandler {

	void retrieveRouteSchedule_ReservationsResponse(Reservation response);
	
	void retrieveRouteSchedule_ReservationsResponseError(ErrorPayload error);

}
