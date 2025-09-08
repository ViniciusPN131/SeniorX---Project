/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="createRoute_RouteScheduleRoute", kind=CommandKind.Create, requestPrimitive="createRoute_RouteScheduleRoute", responsePrimitive="createRoute_RouteScheduleRouteResponse")
public interface CreateRoute_RouteScheduleRoute extends MessageHandler {
    
    public RouteSchedule createRoute_RouteScheduleRoute(RouteSchedule toCreate);
    
}
