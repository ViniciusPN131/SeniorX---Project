/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the Validation entity.
 */
@CommandDescription(name="createValidation", kind=CommandKind.Create, requestPrimitive="createValidation", responsePrimitive="createValidationResponse")
public interface CreateValidation extends MessageHandler {
    
    public Validation createValidation(Validation toCreate);
    
}
