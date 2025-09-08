/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the routes attribute of rideGroup entity.\nThis primitive requires the header 'entity_parent_id' with id of parent rideGroup entity.
 */
@CommandDescription(name="retrieveRideGroup_Routes", kind=CommandKind.Retrieve, requestPrimitive="retrieveRideGroup_Routes", responsePrimitive="retrieveRideGroup_RoutesResponse")
public interface RetrieveRideGroup_Routes extends MessageHandler {
    
    public Route retrieveRideGroup_Routes(Route.GetRequest id);
    
}
