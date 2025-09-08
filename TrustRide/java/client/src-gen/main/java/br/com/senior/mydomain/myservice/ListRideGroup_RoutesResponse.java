/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listRideGroup_Routes
 */
@CommandDescription(name="listRideGroup_RoutesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listRideGroup_RoutesResponse")
public interface ListRideGroup_RoutesResponse extends MessageHandler {

	void listRideGroup_RoutesResponse(Route.PagedResults response);
	
	void listRideGroup_RoutesResponseError(ErrorPayload error);

}
