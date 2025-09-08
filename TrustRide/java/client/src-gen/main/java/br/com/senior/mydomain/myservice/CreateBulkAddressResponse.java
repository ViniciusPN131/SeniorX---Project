/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for createBulkAddress
 */
@CommandDescription(name="createBulkAddressResponse", kind=CommandKind.ResponseCommand, requestPrimitive="createBulkAddressResponse")
public interface CreateBulkAddressResponse extends MessageHandler {

	void createBulkAddressResponse(CreateBulkAddressOutput response);
	
	void createBulkAddressResponseError(ErrorPayload error);

}
