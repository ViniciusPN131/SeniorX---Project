/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeRoute
 */
@CommandDescription(name="createMergeRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeRouteResponse")
public interface CreateMergeRouteResponse extends MessageHandler {

	void createMergeRouteResponse(Route response);
	
	void createMergeRouteResponseError(ErrorPayload error);

}
