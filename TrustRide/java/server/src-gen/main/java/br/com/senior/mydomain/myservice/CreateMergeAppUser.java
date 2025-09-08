/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the AppUser entity.
 */
@CommandDescription(name="createMergeAppUser", kind=CommandKind.CreateMerge, requestPrimitive="createMergeAppUser", responsePrimitive="createMergeAppUserResponse")
public interface CreateMergeAppUser extends MessageHandler {
    
    public AppUser createMergeAppUser(AppUser toCreateMerge);
    
}
