/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeRoute_RouteSchedules
 */
@CommandDescription(name="createMergeRoute_RouteSchedulesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeRoute_RouteSchedulesResponse")
public interface CreateMergeRoute_RouteSchedulesResponse extends MessageHandler {

	void createMergeRoute_RouteSchedulesResponse(RouteSchedule response);
	
	void createMergeRoute_RouteSchedulesResponseError(ErrorPayload error);

}
