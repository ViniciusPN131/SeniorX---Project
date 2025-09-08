/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="updateRoute_RouteSchedules", kind=CommandKind.Update, requestPrimitive="updateRoute_RouteSchedules", responsePrimitive="updateRoute_RouteSchedulesResponse")
public interface UpdateRoute_RouteSchedules extends MessageHandler {
    
    public RouteSchedule updateRoute_RouteSchedules(RouteSchedule toUpdate);
    
}
