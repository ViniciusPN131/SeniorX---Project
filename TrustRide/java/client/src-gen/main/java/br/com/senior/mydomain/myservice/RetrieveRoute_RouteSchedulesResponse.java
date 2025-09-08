/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for retrieveRoute_RouteSchedules
 */
@CommandDescription(name="retrieveRoute_RouteSchedulesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="retrieveRoute_RouteSchedulesResponse")
public interface RetrieveRoute_RouteSchedulesResponse extends MessageHandler {

	void retrieveRoute_RouteSchedulesResponse(RouteSchedule response);
	
	void retrieveRoute_RouteSchedulesResponseError(ErrorPayload error);

}
