/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for importRideGroup
 */
@CommandDescription(name="importRideGroupResponse", kind=CommandKind.ResponseCommand, requestPrimitive="importRideGroupResponse")
public interface ImportRideGroupResponse extends MessageHandler {

	void importRideGroupResponse(ImportRideGroupOutput response);
	
	void importRideGroupResponseError(ErrorPayload error);

}
