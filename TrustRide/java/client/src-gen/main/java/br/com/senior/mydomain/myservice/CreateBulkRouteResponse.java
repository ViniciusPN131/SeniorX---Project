/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createBulkRoute
 */
@CommandDescription(name="createBulkRouteResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createBulkRouteResponse")
public interface CreateBulkRouteResponse extends MessageHandler {

	void createBulkRouteResponse(CreateBulkRouteOutput response);
	
	void createBulkRouteResponseError(ErrorPayload error);

}
