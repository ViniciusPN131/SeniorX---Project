/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the RouteSchedule entity.
 */
@CommandDescription(name="updateRouteSchedule", kind=CommandKind.Update, requestPrimitive="updateRouteSchedule", responsePrimitive="updateRouteScheduleResponse")
public interface UpdateRouteSchedule extends MessageHandler {
    
    public RouteSchedule updateRouteSchedule(RouteSchedule toUpdate);
    
}
