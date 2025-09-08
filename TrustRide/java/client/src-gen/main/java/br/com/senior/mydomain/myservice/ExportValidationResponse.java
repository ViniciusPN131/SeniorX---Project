/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for exportValidation
 */
@CommandDescription(name="exportValidationResponse", kind=CommandKind.ResponseCommand, requestPrimitive="exportValidationResponse")
public interface ExportValidationResponse extends MessageHandler {

	void exportValidationResponse(ExportValidationOutput response);
	
	void exportValidationResponseError(ErrorPayload error);

}
