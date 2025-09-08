/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateRouteSchedule
 */
@CommandDescription(name="updateRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateRouteScheduleResponse")
public interface UpdateRouteScheduleResponse extends MessageHandler {

	void updateRouteScheduleResponse(RouteSchedule response);
	
	void updateRouteScheduleResponseError(ErrorPayload error);

}
