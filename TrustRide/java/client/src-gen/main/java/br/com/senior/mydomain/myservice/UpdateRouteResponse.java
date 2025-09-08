/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateRoute
 */
@CommandDescription(name="updateRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateRouteResponse")
public interface UpdateRouteResponse extends MessageHandler {

	void updateRouteResponse(Route response);
	
	void updateRouteResponseError(ErrorPayload error);

}
