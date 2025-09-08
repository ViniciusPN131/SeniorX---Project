/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the RideGroup entity.
 */
@CommandDescription(name="createMergeRideGroup", kind=CommandKind.CreateMerge, requestPrimitive="createMergeRideGroup", responsePrimitive="createMergeRideGroupResponse")
public interface CreateMergeRideGroup extends MessageHandler {
    
    public RideGroup createMergeRideGroup(RideGroup toCreateMerge);
    
}
