/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateRoute_RouteScheduleRoute
 */
@CommandDescription(name="updateRoute_RouteScheduleRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateRoute_RouteScheduleRouteResponse")
public interface UpdateRoute_RouteScheduleRouteResponse extends MessageHandler {

	void updateRoute_RouteScheduleRouteResponse(RouteSchedule response);
	
	void updateRoute_RouteScheduleRouteResponseError(ErrorPayload error);

}
