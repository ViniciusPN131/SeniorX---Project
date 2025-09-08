/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the AppUser entity.
 */
@CommandDescription(name="updateMergeAppUser", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeAppUser", responsePrimitive="updateMergeAppUserResponse")
public interface UpdateMergeAppUser extends MessageHandler {
    
    public AppUser updateMergeAppUser(AppUser toUpdateMerge);
    
}
