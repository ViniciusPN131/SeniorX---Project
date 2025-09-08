/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeRouteSchedule_Reservations
 */
@CommandDescription(name="createMergeRouteSchedule_ReservationsResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeRouteSchedule_ReservationsResponse")
public interface CreateMergeRouteSchedule_ReservationsResponse extends MessageHandler {

	void createMergeRouteSchedule_ReservationsResponse(Reservation response);
	
	void createMergeRouteSchedule_ReservationsResponseError(ErrorPayload error);

}
