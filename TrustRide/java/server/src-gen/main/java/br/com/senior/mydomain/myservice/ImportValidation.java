/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="importValidation", kind=CommandKind.Action, requestPrimitive="importValidation", responsePrimitive="importValidationResponse")
public interface ImportValidation extends MessageHandler {
    
    public ImportValidationOutput importValidation(ImportValidationInput request);
    
}
