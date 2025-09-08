/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name = "createBulkAppUser", kind = CommandKind.Create, requestPrimitive = "createBulkAppUser", responsePrimitive="")
public interface CreateBulkAppUser extends MessageHandler {
    public CreateBulkAppUserOutput createBulkAppUser(CreateBulkAppUserInput toCreate);
}
