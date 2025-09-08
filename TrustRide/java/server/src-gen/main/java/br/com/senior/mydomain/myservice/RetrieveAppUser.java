/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the AppUser entity.
 */
@CommandDescription(name="retrieveAppUser", kind=CommandKind.Retrieve, requestPrimitive="retrieveAppUser", responsePrimitive="retrieveAppUserResponse")
public interface RetrieveAppUser extends MessageHandler {
    
    public AppUser retrieveAppUser(AppUser.GetRequest id);
    
}
