/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the routeSchedules attribute of route entity.\nThis primitive requires the header 'entity_parent_id' with id of parent route entity.
 */
@CommandDescription(name="retrieveRoute_RouteSchedules", kind=CommandKind.Retrieve, requestPrimitive="retrieveRoute_RouteSchedules", responsePrimitive="retrieveRoute_RouteSchedulesResponse")
public interface RetrieveRoute_RouteSchedules extends MessageHandler {
    
    public RouteSchedule retrieveRoute_RouteSchedules(RouteSchedule.GetRequest id);
    
}
