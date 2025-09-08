/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
 */
@CommandDescription(name="createMergeRideGroup_Routes", kind=CommandKind.CreateMerge, requestPrimitive="createMergeRideGroup_Routes", responsePrimitive="createMergeRideGroup_RoutesResponse")
public interface CreateMergeRideGroup_Routes extends MessageHandler {
    
    public Route createMergeRideGroup_Routes(Route toCreateMerge);
    
}
