/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeRoute_RouteScheduleRoute
 */
@CommandDescription(name="createMergeRoute_RouteScheduleRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeRoute_RouteScheduleRouteResponse")
public interface CreateMergeRoute_RouteScheduleRouteResponse extends MessageHandler {

	void createMergeRoute_RouteScheduleRouteResponse(RouteSchedule response);
	
	void createMergeRoute_RouteScheduleRouteResponseError(ErrorPayload error);

}
