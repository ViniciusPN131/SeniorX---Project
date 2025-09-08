/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateRideGroup
 */
@CommandDescription(name="updateRideGroupResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateRideGroupResponse")
public interface UpdateRideGroupResponse extends MessageHandler {

	void updateRideGroupResponse(RideGroup response);
	
	void updateRideGroupResponseError(ErrorPayload error);

}
