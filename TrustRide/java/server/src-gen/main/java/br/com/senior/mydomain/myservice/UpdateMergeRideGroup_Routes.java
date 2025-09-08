/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
 */
@CommandDescription(name="updateMergeRideGroup_Routes", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeRideGroup_Routes", responsePrimitive="updateMergeRideGroup_RoutesResponse")
public interface UpdateMergeRideGroup_Routes extends MessageHandler {
    
    public Route updateMergeRideGroup_Routes(Route toUpdateMerge);
    
}
