/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the Validation entity.
 */
@CommandDescription(name="deleteValidation", kind=CommandKind.Delete, requestPrimitive="deleteValidation", responsePrimitive="deleteValidationResponse")
public interface DeleteValidation extends MessageHandler {
    
    public void deleteValidation(Validation.Id id);
    
}
