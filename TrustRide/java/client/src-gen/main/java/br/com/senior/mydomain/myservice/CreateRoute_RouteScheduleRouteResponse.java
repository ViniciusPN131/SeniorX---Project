/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createRoute_RouteScheduleRoute
 */
@CommandDescription(name="createRoute_RouteScheduleRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createRoute_RouteScheduleRouteResponse")
public interface CreateRoute_RouteScheduleRouteResponse extends MessageHandler {

	void createRoute_RouteScheduleRouteResponse(RouteSchedule response);
	
	void createRoute_RouteScheduleRouteResponseError(ErrorPayload error);

}
