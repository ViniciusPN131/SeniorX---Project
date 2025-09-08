/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createBulkAppUser
 */
@CommandDescription(name="createBulkAppUserResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createBulkAppUserResponse")
public interface CreateBulkAppUserResponse extends MessageHandler {

	void createBulkAppUserResponse(CreateBulkAppUserOutput response);
	
	void createBulkAppUserResponseError(ErrorPayload error);

}
