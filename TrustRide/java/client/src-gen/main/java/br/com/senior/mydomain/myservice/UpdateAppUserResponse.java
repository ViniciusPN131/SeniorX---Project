/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateAppUser
 */
@CommandDescription(name="updateAppUserResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateAppUserResponse")
public interface UpdateAppUserResponse extends MessageHandler {

	void updateAppUserResponse(AppUser response);
	
	void updateAppUserResponseError(ErrorPayload error);

}
