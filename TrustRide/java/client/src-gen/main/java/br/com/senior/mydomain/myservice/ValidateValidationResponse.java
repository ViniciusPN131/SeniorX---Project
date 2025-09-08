/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for validateValidation
 */
@CommandDescription(name="validateValidationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="validateValidationResponse")
public interface ValidateValidationResponse extends MessageHandler {

	void validateValidationResponse(ValidateValidationOutput response);
	
	void validateValidationResponseError(ErrorPayload error);

}
