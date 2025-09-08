/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the AppUser entity.
 */
@CommandDescription(name="listAppUser", kind=CommandKind.List, requestPrimitive="listAppUser", responsePrimitive="listAppUserResponse")
public interface ListAppUser extends MessageHandler {
    
    public AppUser.PagedResults listAppUser(AppUser.PageRequest pageRequest);
    
}
