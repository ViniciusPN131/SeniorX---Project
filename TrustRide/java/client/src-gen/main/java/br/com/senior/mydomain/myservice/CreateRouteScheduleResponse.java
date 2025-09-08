/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createRouteSchedule
 */
@CommandDescription(name="createRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createRouteScheduleResponse")
public interface CreateRouteScheduleResponse extends MessageHandler {

	void createRouteScheduleResponse(RouteSchedule response);
	
	void createRouteScheduleResponseError(ErrorPayload error);

}
