/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the RouteSchedule entity.
 */
@CommandDescription(name="listRouteSchedule", kind=CommandKind.List, requestPrimitive="listRouteSchedule", responsePrimitive="listRouteScheduleResponse")
public interface ListRouteSchedule extends MessageHandler {
    
    public RouteSchedule.PagedResults listRouteSchedule(RouteSchedule.PageRequest pageRequest);
    
}
