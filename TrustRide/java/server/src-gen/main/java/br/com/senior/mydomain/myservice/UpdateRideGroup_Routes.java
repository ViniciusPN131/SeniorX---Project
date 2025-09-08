/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
 */
@CommandDescription(name="updateRideGroup_Routes", kind=CommandKind.Update, requestPrimitive="updateRideGroup_Routes", responsePrimitive="updateRideGroup_RoutesResponse")
public interface UpdateRideGroup_Routes extends MessageHandler {
    
    public Route updateRideGroup_Routes(Route toUpdate);
    
}
