/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="retrieveRoute_RouteScheduleRoute", kind=CommandKind.Retrieve, requestPrimitive="retrieveRoute_RouteScheduleRoute", responsePrimitive="retrieveRoute_RouteScheduleRouteResponse")
public interface RetrieveRoute_RouteScheduleRoute extends MessageHandler {
    
    public RouteSchedule retrieveRoute_RouteScheduleRoute(RouteSchedule.GetRequest id);
    
}
