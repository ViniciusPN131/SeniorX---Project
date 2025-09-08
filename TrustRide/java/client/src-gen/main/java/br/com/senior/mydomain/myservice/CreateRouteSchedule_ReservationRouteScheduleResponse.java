/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createRouteSchedule_ReservationRouteSchedule
 */
@CommandDescription(name="createRouteSchedule_ReservationRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createRouteSchedule_ReservationRouteScheduleResponse")
public interface CreateRouteSchedule_ReservationRouteScheduleResponse extends MessageHandler {

	void createRouteSchedule_ReservationRouteScheduleResponse(Reservation response);
	
	void createRouteSchedule_ReservationRouteScheduleResponseError(ErrorPayload error);

}
