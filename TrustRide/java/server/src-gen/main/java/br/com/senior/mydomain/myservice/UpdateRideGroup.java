/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the RideGroup entity.
 */
@CommandDescription(name="updateRideGroup", kind=CommandKind.Update, requestPrimitive="updateRideGroup", responsePrimitive="updateRideGroupResponse")
public interface UpdateRideGroup extends MessageHandler {
    
    public RideGroup updateRideGroup(RideGroup toUpdate);
    
}
