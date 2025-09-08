/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeRoute_RouteSchedules
 */
@CommandDescription(name="updateMergeRoute_RouteSchedulesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeRoute_RouteSchedulesResponse")
public interface UpdateMergeRoute_RouteSchedulesResponse extends MessageHandler {

	void updateMergeRoute_RouteSchedulesResponse(RouteSchedule response);
	
	void updateMergeRoute_RouteSchedulesResponseError(ErrorPayload error);

}
