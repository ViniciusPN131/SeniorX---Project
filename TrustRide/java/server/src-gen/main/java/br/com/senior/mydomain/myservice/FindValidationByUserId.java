/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="findValidationByUserId", kind=CommandKind.Query, requestPrimitive="findValidationByUserId", responsePrimitive="findValidationByUserIdResponse")
public interface FindValidationByUserId extends MessageHandler {
    
    public FindValidationByUserIdOutput findValidationByUserId(FindValidationByUserIdInput request);
    
}
