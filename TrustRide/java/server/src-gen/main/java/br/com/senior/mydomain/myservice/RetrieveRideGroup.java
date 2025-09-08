/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the RideGroup entity.
 */
@CommandDescription(name="retrieveRideGroup", kind=CommandKind.Retrieve, requestPrimitive="retrieveRideGroup", responsePrimitive="retrieveRideGroupResponse")
public interface RetrieveRideGroup extends MessageHandler {
    
    public RideGroup retrieveRideGroup(RideGroup.GetRequest id);
    
}
