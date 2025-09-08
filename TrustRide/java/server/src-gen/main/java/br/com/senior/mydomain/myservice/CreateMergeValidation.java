/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the Validation entity.
 */
@CommandDescription(name="createMergeValidation", kind=CommandKind.CreateMerge, requestPrimitive="createMergeValidation", responsePrimitive="createMergeValidationResponse")
public interface CreateMergeValidation extends MessageHandler {
    
    public Validation createMergeValidation(Validation toCreateMerge);
    
}
