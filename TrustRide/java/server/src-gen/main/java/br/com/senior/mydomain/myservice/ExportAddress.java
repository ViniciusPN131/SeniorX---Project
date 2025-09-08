/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="exportAddress", kind=CommandKind.Query, requestPrimitive="exportAddress", responsePrimitive="exportAddressResponse")
public interface ExportAddress extends MessageHandler {
    
    public ExportAddressOutput exportAddress(ExportAddressInput request);
    
}
