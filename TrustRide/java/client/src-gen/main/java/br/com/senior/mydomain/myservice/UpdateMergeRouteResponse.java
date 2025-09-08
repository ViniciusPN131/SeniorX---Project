/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeRoute
 */
@CommandDescription(name="updateMergeRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeRouteResponse")
public interface UpdateMergeRouteResponse extends MessageHandler {

	void updateMergeRouteResponse(Route response);
	
	void updateMergeRouteResponseError(ErrorPayload error);

}
