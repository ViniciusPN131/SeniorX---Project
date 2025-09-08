/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for importAddress
 */
@CommandDescription(name="importAddressResponse", kind=CommandKind.ResponseCommand, requestPrimitive="importAddressResponse")
public interface ImportAddressResponse extends MessageHandler {

	void importAddressResponse(ImportAddressOutput response);
	
	void importAddressResponseError(ErrorPayload error);

}
