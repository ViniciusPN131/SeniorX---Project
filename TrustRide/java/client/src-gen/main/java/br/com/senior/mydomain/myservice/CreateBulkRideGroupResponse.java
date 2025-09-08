/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createBulkRideGroup
 */
@CommandDescription(name="createBulkRideGroupResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createBulkRideGroupResponse")
public interface CreateBulkRideGroupResponse extends MessageHandler {

	void createBulkRideGroupResponse(CreateBulkRideGroupOutput response);
	
	void createBulkRideGroupResponseError(ErrorPayload error);

}
