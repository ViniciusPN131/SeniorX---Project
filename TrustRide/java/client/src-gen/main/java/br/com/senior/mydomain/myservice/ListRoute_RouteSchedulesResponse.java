/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listRoute_RouteSchedules
 */
@CommandDescription(name="listRoute_RouteSchedulesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listRoute_RouteSchedulesResponse")
public interface ListRoute_RouteSchedulesResponse extends MessageHandler {

	void listRoute_RouteSchedulesResponse(RouteSchedule.PagedResults response);
	
	void listRoute_RouteSchedulesResponseError(ErrorPayload error);

}
