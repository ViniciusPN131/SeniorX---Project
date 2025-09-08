/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name = "createBulkRideGroup", kind = CommandKind.Create, requestPrimitive = "createBulkRideGroup", responsePrimitive="")
public interface CreateBulkRideGroup extends MessageHandler {
    public CreateBulkRideGroupOutput createBulkRideGroup(CreateBulkRideGroupInput toCreate);
}
