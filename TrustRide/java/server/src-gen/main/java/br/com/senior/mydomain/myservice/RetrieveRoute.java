/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

/**
 * The 'retrieve' request primitive for the Route entity.
 */
@CommandDescription(name="retrieveRoute", kind=CommandKind.Retrieve, requestPrimitive="retrieveRoute", responsePrimitive="retrieveRouteResponse")
public interface RetrieveRoute extends MessageHandler {
    
    public Route retrieveRoute(Route.GetRequest id);
    
}
