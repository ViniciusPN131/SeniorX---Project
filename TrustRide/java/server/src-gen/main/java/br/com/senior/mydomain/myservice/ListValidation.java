/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the Validation entity.
 */
@CommandDescription(name="listValidation", kind=CommandKind.List, requestPrimitive="listValidation", responsePrimitive="listValidationResponse")
public interface ListValidation extends MessageHandler {
    
    public Validation.PagedResults listValidation(Validation.PageRequest pageRequest);
    
}
