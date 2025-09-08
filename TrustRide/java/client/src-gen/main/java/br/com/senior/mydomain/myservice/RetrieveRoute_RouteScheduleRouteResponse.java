/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for retrieveRoute_RouteScheduleRoute
 */
@CommandDescription(name="retrieveRoute_RouteScheduleRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="retrieveRoute_RouteScheduleRouteResponse")
public interface RetrieveRoute_RouteScheduleRouteResponse extends MessageHandler {

	void retrieveRoute_RouteScheduleRouteResponse(RouteSchedule response);
	
	void retrieveRoute_RouteScheduleRouteResponseError(ErrorPayload error);

}
