/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeRoute_RouteScheduleRoute
 */
@CommandDescription(name="updateMergeRoute_RouteScheduleRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeRoute_RouteScheduleRouteResponse")
public interface UpdateMergeRoute_RouteScheduleRouteResponse extends MessageHandler {

	void updateMergeRoute_RouteScheduleRouteResponse(RouteSchedule response);
	
	void updateMergeRoute_RouteScheduleRouteResponseError(ErrorPayload error);

}
