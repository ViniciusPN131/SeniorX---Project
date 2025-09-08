/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="deleteRoute_RouteScheduleRoute", kind=CommandKind.Delete, requestPrimitive="deleteRoute_RouteScheduleRoute", responsePrimitive="deleteRoute_RouteScheduleRouteResponse")
public interface DeleteRoute_RouteScheduleRoute extends MessageHandler {
    
    public void deleteRoute_RouteScheduleRoute(RouteSchedule.Id id);
    
}
