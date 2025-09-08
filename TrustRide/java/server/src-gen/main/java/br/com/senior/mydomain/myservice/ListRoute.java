/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'list' request primitive for the Route entity.
 */
@CommandDescription(name="listRoute", kind=CommandKind.List, requestPrimitive="listRoute", responsePrimitive="listRouteResponse")
public interface ListRoute extends MessageHandler {
    
    public Route.PagedResults listRoute(Route.PageRequest pageRequest);
    
}
