/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the AppUser entity.
 */
@CommandDescription(name="deleteAppUser", kind=CommandKind.Delete, requestPrimitive="deleteAppUser", responsePrimitive="deleteAppUserResponse")
public interface DeleteAppUser extends MessageHandler {
    
    public void deleteAppUser(AppUser.Id id);
    
}
