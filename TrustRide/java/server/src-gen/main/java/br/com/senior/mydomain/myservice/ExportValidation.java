/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="exportValidation", kind=CommandKind.Query, requestPrimitive="exportValidation", responsePrimitive="exportValidationResponse")
public interface ExportValidation extends MessageHandler {
    
    public ExportValidationOutput exportValidation(ExportValidationInput request);
    
}
