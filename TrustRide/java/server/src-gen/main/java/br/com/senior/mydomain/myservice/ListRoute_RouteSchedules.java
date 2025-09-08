/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="listRoute_RouteSchedules", kind=CommandKind.List, requestPrimitive="listRoute_RouteSchedules", responsePrimitive="listRoute_RouteSchedulesResponse")
public interface ListRoute_RouteSchedules extends MessageHandler {
    
    public RouteSchedule.PagedResults listRoute_RouteSchedules(RouteSchedule.PageRequest pageRequest);
    
}
