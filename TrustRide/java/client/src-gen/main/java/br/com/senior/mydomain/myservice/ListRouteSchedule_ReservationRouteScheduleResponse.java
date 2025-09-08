/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listRouteSchedule_ReservationRouteSchedule
 */
@CommandDescription(name="listRouteSchedule_ReservationRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listRouteSchedule_ReservationRouteScheduleResponse")
public interface ListRouteSchedule_ReservationRouteScheduleResponse extends MessageHandler {

	void listRouteSchedule_ReservationRouteScheduleResponse(Reservation.PagedResults response);
	
	void listRouteSchedule_ReservationRouteScheduleResponseError(ErrorPayload error);

}
