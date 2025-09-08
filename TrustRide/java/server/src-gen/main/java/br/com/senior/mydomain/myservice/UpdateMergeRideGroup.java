/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the RideGroup entity.
 */
@CommandDescription(name="updateMergeRideGroup", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeRideGroup", responsePrimitive="updateMergeRideGroupResponse")
public interface UpdateMergeRideGroup extends MessageHandler {
    
    public RideGroup updateMergeRideGroup(RideGroup toUpdateMerge);
    
}
