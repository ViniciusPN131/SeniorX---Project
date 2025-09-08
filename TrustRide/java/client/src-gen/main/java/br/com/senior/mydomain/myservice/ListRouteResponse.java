/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listRoute
 */
@CommandDescription(name="listRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listRouteResponse")
public interface ListRouteResponse extends MessageHandler {

	void listRouteResponse(Route.PagedResults response);
	
	void listRouteResponseError(ErrorPayload error);

}
