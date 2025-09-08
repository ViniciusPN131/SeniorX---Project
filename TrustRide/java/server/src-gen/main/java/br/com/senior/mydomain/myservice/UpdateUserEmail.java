/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="updateUserEmail", kind=CommandKind.Action, requestPrimitive="updateUserEmail", responsePrimitive="updateUserEmailResponse")
public interface UpdateUserEmail extends MessageHandler {
    
    public UpdateUserEmailOutput updateUserEmail(UpdateUserEmailInput request);
    
}
