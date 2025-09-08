/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name = "createBulkValidation", kind = CommandKind.Create, requestPrimitive = "createBulkValidation", responsePrimitive="")
public interface CreateBulkValidation extends MessageHandler {
    public CreateBulkValidationOutput createBulkValidation(CreateBulkValidationInput toCreate);
}
