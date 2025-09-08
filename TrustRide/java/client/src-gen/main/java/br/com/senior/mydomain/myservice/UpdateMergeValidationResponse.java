/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateMergeValidation
 */
@CommandDescription(name="updateMergeValidationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateMergeValidationResponse")
public interface UpdateMergeValidationResponse extends MessageHandler {

	void updateMergeValidationResponse(Validation response);
	
	void updateMergeValidationResponseError(ErrorPayload error);

}
