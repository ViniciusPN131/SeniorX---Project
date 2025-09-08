/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createBulkRouteSchedule
 */
@CommandDescription(name="createBulkRouteScheduleResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createBulkRouteScheduleResponse")
public interface CreateBulkRouteScheduleResponse extends MessageHandler {

	void createBulkRouteScheduleResponse(CreateBulkRouteScheduleOutput response);
	
	void createBulkRouteScheduleResponseError(ErrorPayload error);

}
