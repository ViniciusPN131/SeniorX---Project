/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the route attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="updateMergeRoute_RouteScheduleRoute", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeRoute_RouteScheduleRoute", responsePrimitive="updateMergeRoute_RouteScheduleRouteResponse")
public interface UpdateMergeRoute_RouteScheduleRoute extends MessageHandler {
    
    public RouteSchedule updateMergeRoute_RouteScheduleRoute(RouteSchedule toUpdateMerge);
    
}
