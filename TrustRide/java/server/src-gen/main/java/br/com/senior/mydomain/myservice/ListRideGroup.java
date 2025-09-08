/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the RideGroup entity.
 */
@CommandDescription(name="listRideGroup", kind=CommandKind.List, requestPrimitive="listRideGroup", responsePrimitive="listRideGroupResponse")
public interface ListRideGroup extends MessageHandler {
    
    public RideGroup.PagedResults listRideGroup(RideGroup.PageRequest pageRequest);
    
}
