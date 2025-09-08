/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'update' request primitive for the Route entity.
 */
@CommandDescription(name="updateRoute", kind=CommandKind.Update, requestPrimitive="updateRoute", responsePrimitive="updateRouteResponse")
public interface UpdateRoute extends MessageHandler {
    
    public Route updateRoute(Route toUpdate);
    
}
