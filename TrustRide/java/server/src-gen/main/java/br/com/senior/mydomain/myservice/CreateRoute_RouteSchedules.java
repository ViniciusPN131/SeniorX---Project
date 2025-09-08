/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="createRoute_RouteSchedules", kind=CommandKind.Create, requestPrimitive="createRoute_RouteSchedules", responsePrimitive="createRoute_RouteSchedulesResponse")
public interface CreateRoute_RouteSchedules extends MessageHandler {
    
    public RouteSchedule createRoute_RouteSchedules(RouteSchedule toCreate);
    
}
