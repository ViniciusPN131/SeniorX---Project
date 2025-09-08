/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createValidation
 */
@CommandDescription(name="createValidationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createValidationResponse")
public interface CreateValidationResponse extends MessageHandler {

	void createValidationResponse(Validation response);
	
	void createValidationResponseError(ErrorPayload error);

}
