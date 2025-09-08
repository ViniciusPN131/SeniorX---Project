/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createMergeAppUser
 */
@CommandDescription(name="createMergeAppUserResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createMergeAppUserResponse")
public interface CreateMergeAppUserResponse extends MessageHandler {

	void createMergeAppUserResponse(AppUser response);
	
	void createMergeAppUserResponseError(ErrorPayload error);

}
