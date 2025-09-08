/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createRoute_RouteSchedules
 */
@CommandDescription(name="createRoute_RouteSchedulesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createRoute_RouteSchedulesResponse")
public interface CreateRoute_RouteSchedulesResponse extends MessageHandler {

	void createRoute_RouteSchedulesResponse(RouteSchedule response);
	
	void createRoute_RouteSchedulesResponseError(ErrorPayload error);

}
