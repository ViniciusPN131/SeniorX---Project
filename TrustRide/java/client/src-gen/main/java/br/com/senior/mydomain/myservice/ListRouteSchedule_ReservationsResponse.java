/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listRouteSchedule_Reservations
 */
@CommandDescription(name="listRouteSchedule_ReservationsResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listRouteSchedule_ReservationsResponse")
public interface ListRouteSchedule_ReservationsResponse extends MessageHandler {

	void listRouteSchedule_ReservationsResponse(Reservation.PagedResults response);
	
	void listRouteSchedule_ReservationsResponseError(ErrorPayload error);

}
