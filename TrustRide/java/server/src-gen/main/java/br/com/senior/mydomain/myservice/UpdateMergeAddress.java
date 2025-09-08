/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the Address entity.
 */
@CommandDescription(name="updateMergeAddress", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeAddress", responsePrimitive="updateMergeAddressResponse")
public interface UpdateMergeAddress extends MessageHandler {
    
    public Address updateMergeAddress(Address toUpdateMerge);
    
}
