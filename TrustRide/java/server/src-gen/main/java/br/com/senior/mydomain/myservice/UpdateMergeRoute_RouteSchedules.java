/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="updateMergeRoute_RouteSchedules", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeRoute_RouteSchedules", responsePrimitive="updateMergeRoute_RouteSchedulesResponse")
public interface UpdateMergeRoute_RouteSchedules extends MessageHandler {
    
    public RouteSchedule updateMergeRoute_RouteSchedules(RouteSchedule toUpdateMerge);
    
}
