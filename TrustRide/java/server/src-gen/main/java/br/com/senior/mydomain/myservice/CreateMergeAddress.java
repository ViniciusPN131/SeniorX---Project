/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the Address entity.
 */
@CommandDescription(name="createMergeAddress", kind=CommandKind.CreateMerge, requestPrimitive="createMergeAddress", responsePrimitive="createMergeAddressResponse")
public interface CreateMergeAddress extends MessageHandler {
    
    public Address createMergeAddress(Address toCreateMerge);
    
}
