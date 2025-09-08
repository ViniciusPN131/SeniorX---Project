/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="importAddress", kind=CommandKind.Action, requestPrimitive="importAddress", responsePrimitive="importAddressResponse")
public interface ImportAddress extends MessageHandler {
    
    public ImportAddressOutput importAddress(ImportAddressInput request);
    
}
