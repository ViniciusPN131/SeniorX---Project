/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for retrieveRideGroup_Routes
 */
@CommandDescription(name="retrieveRideGroup_RoutesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="retrieveRideGroup_RoutesResponse")
public interface RetrieveRideGroup_RoutesResponse extends MessageHandler {

	void retrieveRideGroup_RoutesResponse(Route response);
	
	void retrieveRideGroup_RoutesResponseError(ErrorPayload error);

}
