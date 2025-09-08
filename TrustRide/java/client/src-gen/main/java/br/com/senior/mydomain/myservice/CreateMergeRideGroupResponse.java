/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeRideGroup
 */
@CommandDescription(name="createMergeRideGroupResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeRideGroupResponse")
public interface CreateMergeRideGroupResponse extends MessageHandler {

	void createMergeRideGroupResponse(RideGroup response);
	
	void createMergeRideGroupResponseError(ErrorPayload error);

}
