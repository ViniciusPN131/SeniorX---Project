/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeRouteSchedule_ReservationRouteSchedule
 */
@CommandDescription(name="createMergeRouteSchedule_ReservationRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeRouteSchedule_ReservationRouteScheduleResponse")
public interface CreateMergeRouteSchedule_ReservationRouteScheduleResponse extends MessageHandler {

	void createMergeRouteSchedule_ReservationRouteScheduleResponse(Reservation response);
	
	void createMergeRouteSchedule_ReservationRouteScheduleResponseError(ErrorPayload error);

}
