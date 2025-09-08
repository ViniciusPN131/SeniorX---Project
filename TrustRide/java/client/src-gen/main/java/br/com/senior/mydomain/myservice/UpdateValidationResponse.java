/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateValidation
 */
@CommandDescription(name="updateValidationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateValidationResponse")
public interface UpdateValidationResponse extends MessageHandler {

	void updateValidationResponse(Validation response);
	
	void updateValidationResponseError(ErrorPayload error);

}
