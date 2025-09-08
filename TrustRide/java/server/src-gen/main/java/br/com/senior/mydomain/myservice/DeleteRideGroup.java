/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the RideGroup entity.
 */
@CommandDescription(name="deleteRideGroup", kind=CommandKind.Delete, requestPrimitive="deleteRideGroup", responsePrimitive="deleteRideGroupResponse")
public interface DeleteRideGroup extends MessageHandler {
    
    public void deleteRideGroup(RideGroup.Id id);
    
}
