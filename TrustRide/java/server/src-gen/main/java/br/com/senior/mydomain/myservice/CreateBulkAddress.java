/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name = "createBulkAddress", kind = CommandKind.Create, requestPrimitive = "createBulkAddress", responsePrimitive="")
public interface CreateBulkAddress extends MessageHandler {
    public CreateBulkAddressOutput createBulkAddress(CreateBulkAddressInput toCreate);
}
