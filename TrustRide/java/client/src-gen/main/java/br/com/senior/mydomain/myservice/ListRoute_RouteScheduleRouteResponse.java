/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listRoute_RouteScheduleRoute
 */
@CommandDescription(name="listRoute_RouteScheduleRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listRoute_RouteScheduleRouteResponse")
public interface ListRoute_RouteScheduleRouteResponse extends MessageHandler {

	void listRoute_RouteScheduleRouteResponse(RouteSchedule.PagedResults response);
	
	void listRoute_RouteScheduleRouteResponseError(ErrorPayload error);

}
