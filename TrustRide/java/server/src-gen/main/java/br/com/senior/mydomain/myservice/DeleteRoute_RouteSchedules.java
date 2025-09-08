/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="deleteRoute_RouteSchedules", kind=CommandKind.Delete, requestPrimitive="deleteRoute_RouteSchedules", responsePrimitive="deleteRoute_RouteSchedulesResponse")
public interface DeleteRoute_RouteSchedules extends MessageHandler {
    
    public void deleteRoute_RouteSchedules(RouteSchedule.Id id);
    
}
