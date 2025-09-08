/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="updateRoute_RouteScheduleRoute", kind=CommandKind.Update, requestPrimitive="updateRoute_RouteScheduleRoute", responsePrimitive="updateRoute_RouteScheduleRouteResponse")
public interface UpdateRoute_RouteScheduleRoute extends MessageHandler {
    
    public RouteSchedule updateRoute_RouteScheduleRoute(RouteSchedule toUpdate);
    
}
