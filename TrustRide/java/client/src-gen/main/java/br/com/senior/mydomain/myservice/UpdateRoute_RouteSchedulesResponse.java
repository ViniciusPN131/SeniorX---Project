/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateRoute_RouteSchedules
 */
@CommandDescription(name="updateRoute_RouteSchedulesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateRoute_RouteSchedulesResponse")
public interface UpdateRoute_RouteSchedulesResponse extends MessageHandler {

	void updateRoute_RouteSchedulesResponse(RouteSchedule response);
	
	void updateRoute_RouteSchedulesResponseError(ErrorPayload error);

}
