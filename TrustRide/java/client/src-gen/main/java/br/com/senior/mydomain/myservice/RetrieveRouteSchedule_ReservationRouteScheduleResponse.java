/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for retrieveRouteSchedule_ReservationRouteSchedule
 */
@CommandDescription(name="retrieveRouteSchedule_ReservationRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="retrieveRouteSchedule_ReservationRouteScheduleResponse")
public interface RetrieveRouteSchedule_ReservationRouteScheduleResponse extends MessageHandler {

	void retrieveRouteSchedule_ReservationRouteScheduleResponse(Reservation response);
	
	void retrieveRouteSchedule_ReservationRouteScheduleResponseError(ErrorPayload error);

}
