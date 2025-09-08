/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateRouteSchedule_Reservations
 */
@CommandDescription(name="updateRouteSchedule_ReservationsResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateRouteSchedule_ReservationsResponse")
public interface UpdateRouteSchedule_ReservationsResponse extends MessageHandler {

	void updateRouteSchedule_ReservationsResponse(Reservation response);
	
	void updateRouteSchedule_ReservationsResponseError(ErrorPayload error);

}
