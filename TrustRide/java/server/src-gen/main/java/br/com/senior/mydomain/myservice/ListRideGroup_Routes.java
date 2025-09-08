/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
 */
@CommandDescription(name="listRideGroup_Routes", kind=CommandKind.List, requestPrimitive="listRideGroup_Routes", responsePrimitive="listRideGroup_RoutesResponse")
public interface ListRideGroup_Routes extends MessageHandler {
    
    public Route.PagedResults listRideGroup_Routes(Route.PageRequest pageRequest);
    
}
