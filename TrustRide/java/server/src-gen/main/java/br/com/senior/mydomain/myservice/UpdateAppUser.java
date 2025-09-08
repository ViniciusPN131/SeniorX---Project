/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the AppUser entity.
 */
@CommandDescription(name="updateAppUser", kind=CommandKind.Update, requestPrimitive="updateAppUser", responsePrimitive="updateAppUserResponse")
public interface UpdateAppUser extends MessageHandler {
    
    public AppUser updateAppUser(AppUser toUpdate);
    
}
