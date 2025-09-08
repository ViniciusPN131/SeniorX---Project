/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeRouteSchedule
 */
@CommandDescription(name="createMergeRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeRouteScheduleResponse")
public interface CreateMergeRouteScheduleResponse extends MessageHandler {

	void createMergeRouteScheduleResponse(RouteSchedule response);
	
	void createMergeRouteScheduleResponseError(ErrorPayload error);

}
