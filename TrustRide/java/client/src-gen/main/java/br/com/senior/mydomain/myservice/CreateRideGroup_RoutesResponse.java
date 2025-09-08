/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createRideGroup_Routes
 */
@CommandDescription(name="createRideGroup_RoutesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createRideGroup_RoutesResponse")
public interface CreateRideGroup_RoutesResponse extends MessageHandler {

	void createRideGroup_RoutesResponse(Route response);
	
	void createRideGroup_RoutesResponseError(ErrorPayload error);

}
