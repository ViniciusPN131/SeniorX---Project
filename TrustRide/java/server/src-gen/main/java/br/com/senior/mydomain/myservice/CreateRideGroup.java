/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the RideGroup entity.
 */
@CommandDescription(name="createRideGroup", kind=CommandKind.Create, requestPrimitive="createRideGroup", responsePrimitive="createRideGroupResponse")
public interface CreateRideGroup extends MessageHandler {
    
    public RideGroup createRideGroup(RideGroup toCreate);
    
}
