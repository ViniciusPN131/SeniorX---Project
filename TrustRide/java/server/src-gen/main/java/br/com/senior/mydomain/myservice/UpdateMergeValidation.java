/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the Validation entity.
 */
@CommandDescription(name="updateMergeValidation", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeValidation", responsePrimitive="updateMergeValidationResponse")
public interface UpdateMergeValidation extends MessageHandler {
    
    public Validation updateMergeValidation(Validation toUpdateMerge);
    
}
