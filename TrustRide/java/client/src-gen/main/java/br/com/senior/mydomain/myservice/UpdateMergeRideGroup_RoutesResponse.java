/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeRideGroup_Routes
 */
@CommandDescription(name="updateMergeRideGroup_RoutesResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeRideGroup_RoutesResponse")
public interface UpdateMergeRideGroup_RoutesResponse extends MessageHandler {

	void updateMergeRideGroup_RoutesResponse(Route response);
	
	void updateMergeRideGroup_RoutesResponseError(ErrorPayload error);

}
