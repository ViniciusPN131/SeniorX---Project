/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listValidation
 */
@CommandDescription(name="listValidationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listValidationResponse")
public interface ListValidationResponse extends MessageHandler {

	void listValidationResponse(Validation.PagedResults response);
	
	void listValidationResponseError(ErrorPayload error);

}
