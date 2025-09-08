/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeRouteSchedule_Reservations
 */
@CommandDescription(name="updateMergeRouteSchedule_ReservationsResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeRouteSchedule_ReservationsResponse")
public interface UpdateMergeRouteSchedule_ReservationsResponse extends MessageHandler {

	void updateMergeRouteSchedule_ReservationsResponse(Reservation response);
	
	void updateMergeRouteSchedule_ReservationsResponseError(ErrorPayload error);

}
