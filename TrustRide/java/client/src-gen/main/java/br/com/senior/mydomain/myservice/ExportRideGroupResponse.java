/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for exportRideGroup
 */
@CommandDescription(name="exportRideGroupResponse", kind=CommandKind.ResponseCommand, requestPrimitive="exportRideGroupResponse")
public interface ExportRideGroupResponse extends MessageHandler {

	void exportRideGroupResponse(ExportRideGroupOutput response);
	
	void exportRideGroupResponseError(ErrorPayload error);

}
