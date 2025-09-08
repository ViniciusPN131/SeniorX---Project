/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listAppUser
 */
@CommandDescription(name="listAppUserResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listAppUserResponse")
public interface ListAppUserResponse extends MessageHandler {

	void listAppUserResponse(AppUser.PagedResults response);
	
	void listAppUserResponseError(ErrorPayload error);

}
