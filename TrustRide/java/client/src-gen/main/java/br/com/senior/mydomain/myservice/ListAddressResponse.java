/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for listAddress
 */
@CommandDescription(name="listAddressResponse", kind=CommandKind.ResponseCommand, requestPrimitive="listAddressResponse")
public interface ListAddressResponse extends MessageHandler {

	void listAddressResponse(Address.PagedResults response);
	
	void listAddressResponseError(ErrorPayload error);

}
