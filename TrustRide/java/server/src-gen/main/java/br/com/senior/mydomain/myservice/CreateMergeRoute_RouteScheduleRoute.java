/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="createMergeRoute_RouteScheduleRoute", kind=CommandKind.CreateMerge, requestPrimitive="createMergeRoute_RouteScheduleRoute", responsePrimitive="createMergeRoute_RouteScheduleRouteResponse")
public interface CreateMergeRoute_RouteScheduleRoute extends MessageHandler {
    
    public RouteSchedule createMergeRoute_RouteScheduleRoute(RouteSchedule toCreateMerge);
    
}
