/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'create' request primitive for the Route entity.
 */
@CommandDescription(name="createRoute", kind=CommandKind.Create, requestPrimitive="createRoute", responsePrimitive="createRouteResponse")
public interface CreateRoute extends MessageHandler {
    
    public Route createRoute(Route toCreate);
    
}
