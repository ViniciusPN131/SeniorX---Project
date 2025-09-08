/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listRideGroup
 */
@CommandDescription(name="listRideGroupResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listRideGroupResponse")
public interface ListRideGroupResponse extends MessageHandler {

	void listRideGroupResponse(RideGroup.PagedResults response);
	
	void listRideGroupResponseError(ErrorPayload error);

}
