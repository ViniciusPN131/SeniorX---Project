/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="listRoute_RouteScheduleRoute", kind=CommandKind.List, requestPrimitive="listRoute_RouteScheduleRoute", responsePrimitive="listRoute_RouteScheduleRouteResponse")
public interface ListRoute_RouteScheduleRoute extends MessageHandler {
    
    public RouteSchedule.PagedResults listRoute_RouteScheduleRoute(RouteSchedule.PageRequest pageRequest);
    
}
