/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
 */
@CommandDescription(name="createRideGroup_Routes", kind=CommandKind.Create, requestPrimitive="createRideGroup_Routes", responsePrimitive="createRideGroup_RoutesResponse")
public interface CreateRideGroup_Routes extends MessageHandler {
    
    public Route createRideGroup_Routes(Route toCreate);
    
}
