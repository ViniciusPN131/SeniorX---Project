/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the Address entity.
 */
@CommandDescription(name="retrieveAddress", kind=CommandKind.Retrieve, requestPrimitive="retrieveAddress", responsePrimitive="retrieveAddressResponse")
public interface RetrieveAddress extends MessageHandler {
    
    public Address retrieveAddress(Address.GetRequest id);
    
}
