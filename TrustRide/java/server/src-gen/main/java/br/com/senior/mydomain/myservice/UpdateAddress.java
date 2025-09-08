/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the Address entity.
 */
@CommandDescription(name="updateAddress", kind=CommandKind.Update, requestPrimitive="updateAddress", responsePrimitive="updateAddressResponse")
public interface UpdateAddress extends MessageHandler {
    
    public Address updateAddress(Address toUpdate);
    
}
