/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
 */
@CommandDescription(name="deleteRideGroup_Routes", kind=CommandKind.Delete, requestPrimitive="deleteRideGroup_Routes", responsePrimitive="deleteRideGroup_RoutesResponse")
public interface DeleteRideGroup_Routes extends MessageHandler {
    
    public void deleteRideGroup_Routes(Route.Id id);
    
}
