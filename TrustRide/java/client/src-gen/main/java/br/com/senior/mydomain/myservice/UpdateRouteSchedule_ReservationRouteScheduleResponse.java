/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateRouteSchedule_ReservationRouteSchedule
 */
@CommandDescription(name="updateRouteSchedule_ReservationRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateRouteSchedule_ReservationRouteScheduleResponse")
public interface UpdateRouteSchedule_ReservationRouteScheduleResponse extends MessageHandler {

	void updateRouteSchedule_ReservationRouteScheduleResponse(Reservation response);
	
	void updateRouteSchedule_ReservationRouteScheduleResponseError(ErrorPayload error);

}
