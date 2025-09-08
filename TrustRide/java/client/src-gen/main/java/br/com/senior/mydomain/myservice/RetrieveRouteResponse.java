/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for retrieveRoute
 */
@CommandDescription(name="retrieveRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="retrieveRouteResponse")
public interface RetrieveRouteResponse extends MessageHandler {

	void retrieveRouteResponse(Route response);
	
	void retrieveRouteResponseError(ErrorPayload error);

}
