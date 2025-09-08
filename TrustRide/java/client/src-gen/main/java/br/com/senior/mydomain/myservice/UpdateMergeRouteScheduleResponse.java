/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeRouteSchedule
 */
@CommandDescription(name="updateMergeRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeRouteScheduleResponse")
public interface UpdateMergeRouteScheduleResponse extends MessageHandler {

	void updateMergeRouteScheduleResponse(RouteSchedule response);
	
	void updateMergeRouteScheduleResponseError(ErrorPayload error);

}
