/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the AppUser entity.
 */
@CommandDescription(name="createAppUser", kind=CommandKind.Create, requestPrimitive="createAppUser", responsePrimitive="createAppUserResponse")
public interface CreateAppUser extends MessageHandler {
    
    public AppUser createAppUser(AppUser toCreate);
    
}
