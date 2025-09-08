/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'createMerge' request primitive for the Route entity.
 */
@CommandDescription(name="createMergeRoute", kind=CommandKind.CreateMerge, requestPrimitive="createMergeRoute", responsePrimitive="createMergeRouteResponse")
public interface CreateMergeRoute extends MessageHandler {
    
    public Route createMergeRoute(Route toCreateMerge);
    
}
