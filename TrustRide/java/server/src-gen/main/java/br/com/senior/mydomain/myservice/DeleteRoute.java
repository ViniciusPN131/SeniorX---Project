/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'delete' request primitive for the Route entity.
 */
@CommandDescription(name="deleteRoute", kind=CommandKind.Delete, requestPrimitive="deleteRoute", responsePrimitive="deleteRouteResponse")
public interface DeleteRoute extends MessageHandler {
    
    public void deleteRoute(Route.Id id);
    
}
