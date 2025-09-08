/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeRideGroup_Routes
 */
@CommandDescription(name="createMergeRideGroup_RoutesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeRideGroup_RoutesResponse")
public interface CreateMergeRideGroup_RoutesResponse extends MessageHandler {

	void createMergeRideGroup_RoutesResponse(Route response);
	
	void createMergeRideGroup_RoutesResponseError(ErrorPayload error);

}
