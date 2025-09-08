/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createRoute
 */
@CommandDescription(name="createRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createRouteResponse")
public interface CreateRouteResponse extends MessageHandler {

	void createRouteResponse(Route response);
	
	void createRouteResponseError(ErrorPayload error);

}
