/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateRideGroup_Routes
 */
@CommandDescription(name="updateRideGroup_RoutesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateRideGroup_RoutesResponse")
public interface UpdateRideGroup_RoutesResponse extends MessageHandler {

	void updateRideGroup_RoutesResponse(Route response);
	
	void updateRideGroup_RoutesResponseError(ErrorPayload error);

}
