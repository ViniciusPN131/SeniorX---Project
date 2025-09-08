/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the RouteSchedule entity.
 */
@CommandDescription(name="deleteRouteSchedule", kind=CommandKind.Delete, requestPrimitive="deleteRouteSchedule", responsePrimitive="deleteRouteScheduleResponse")
public interface DeleteRouteSchedule extends MessageHandler {
    
    public void deleteRouteSchedule(RouteSchedule.Id id);
    
}
