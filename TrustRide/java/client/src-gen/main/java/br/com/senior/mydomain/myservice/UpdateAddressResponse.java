/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;	

import br.com.senior.messaging.ErrorPayload;
import br.com.senior.messaging.model.CommandDescription;
import br.com.senior.messaging.model.CommandKind;
import br.com.senior.messaging.model.MessageHandler;

/**
 * Response method for updateAddress
 */
@CommandDescription(name="updateAddressResponse", kind=CommandKind.ResponseCommand, requestPrimitive="updateAddressResponse")
public interface UpdateAddressResponse extends MessageHandler {

	void updateAddressResponse(Address response);
	
	void updateAddressResponseError(ErrorPayload error);

}
