/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeRideGroup
 */
@CommandDescription(name="updateMergeRideGroupResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeRideGroupResponse")
public interface UpdateMergeRideGroupResponse extends MessageHandler {

	void updateMergeRideGroupResponse(RideGroup response);
	
	void updateMergeRideGroupResponseError(ErrorPayload error);

}
