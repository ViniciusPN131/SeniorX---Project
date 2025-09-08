/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createAppUser
 */
@CommandDescription(name="createAppUserResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createAppUserResponse")
public interface CreateAppUserResponse extends MessageHandler {

	void createAppUserResponse(AppUser response);
	
	void createAppUserResponseError(ErrorPayload error);

}
