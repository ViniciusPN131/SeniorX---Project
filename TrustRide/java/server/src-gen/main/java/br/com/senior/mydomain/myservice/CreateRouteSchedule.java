/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the RouteSchedule entity.
 */
@CommandDescription(name="createRouteSchedule", kind=CommandKind.Create, requestPrimitive="createRouteSchedule", responsePrimitive="createRouteScheduleResponse")
public interface CreateRouteSchedule extends MessageHandler {
    
    public RouteSchedule createRouteSchedule(RouteSchedule toCreate);
    
}
