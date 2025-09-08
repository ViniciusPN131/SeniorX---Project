/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the RouteSchedule entity.
 */
@CommandDescription(name="updateMergeRouteSchedule", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeRouteSchedule", responsePrimitive="updateMergeRouteScheduleResponse")
public interface UpdateMergeRouteSchedule extends MessageHandler {
    
    public RouteSchedule updateMergeRouteSchedule(RouteSchedule toUpdateMerge);
    
}
