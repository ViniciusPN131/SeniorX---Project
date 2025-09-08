/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the Address entity.
 */
@CommandDescription(name="listAddress", kind=CommandKind.List, requestPrimitive="listAddress", responsePrimitive="listAddressResponse")
public interface ListAddress extends MessageHandler {
    
    public Address.PagedResults listAddress(Address.PageRequest pageRequest);
    
}
