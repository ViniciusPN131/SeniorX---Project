/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="updateRouteSeats", kind=CommandKind.Action, requestPrimitive="updateRouteSeats", responsePrimitive="updateRouteSeatsResponse")
public interface UpdateRouteSeats extends MessageHandler {
    
    public UpdateRouteSeatsOutput updateRouteSeats(UpdateRouteSeatsInput request);
    
}
