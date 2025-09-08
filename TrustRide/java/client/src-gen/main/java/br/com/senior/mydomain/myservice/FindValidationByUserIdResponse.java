/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for findValidationByUserId
 */
@CommandDescription(name="findValidationByUserIdResponse", kind=CommandKind.ResponseCommand, requestPrimitive="findValidationByUserIdResponse")
public interface FindValidationByUserIdResponse extends MessageHandler {

	void findValidationByUserIdResponse(FindValidationByUserIdOutput response);
	
	void findValidationByUserIdResponseError(ErrorPayload error);

}
