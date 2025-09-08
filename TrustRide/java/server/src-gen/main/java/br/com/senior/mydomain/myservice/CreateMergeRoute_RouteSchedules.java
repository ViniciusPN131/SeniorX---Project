/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="createMergeRoute_RouteSchedules", kind=CommandKind.CreateMerge, requestPrimitive="createMergeRoute_RouteSchedules", responsePrimitive="createMergeRoute_RouteSchedulesResponse")
public interface CreateMergeRoute_RouteSchedules extends MessageHandler {
    
    public RouteSchedule createMergeRoute_RouteSchedules(RouteSchedule toCreateMerge);
    
}
