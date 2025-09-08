/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the Validation entity.
 */
@CommandDescription(name="retrieveValidation", kind=CommandKind.Retrieve, requestPrimitive="retrieveValidation", responsePrimitive="retrieveValidationResponse")
public interface RetrieveValidation extends MessageHandler {
    
    public Validation retrieveValidation(Validation.GetRequest id);
    
}
