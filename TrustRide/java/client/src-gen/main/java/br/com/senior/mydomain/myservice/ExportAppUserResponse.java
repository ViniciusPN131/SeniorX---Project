/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for exportAppUser
 */
@CommandDescription(name="exportAppUserResponse", kind=CommandKind.ResponseCommand, requestPrimitive="exportAppUserResponse")
public interface ExportAppUserResponse extends MessageHandler {

	void exportAppUserResponse(ExportAppUserOutput response);
	
	void exportAppUserResponseError(ErrorPayload error);

}
