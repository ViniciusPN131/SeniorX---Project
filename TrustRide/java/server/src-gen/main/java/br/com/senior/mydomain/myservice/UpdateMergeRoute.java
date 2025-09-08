/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'updateMerge' request primitive for the Route entity.
 */
@CommandDescription(name="updateMergeRoute", kind=CommandKind.UpdateMerge, requestPrimitive="updateMergeRoute", responsePrimitive="updateMergeRouteResponse")
public interface UpdateMergeRoute extends MessageHandler {
    
    public Route updateMergeRoute(Route toUpdateMerge);
    
}
