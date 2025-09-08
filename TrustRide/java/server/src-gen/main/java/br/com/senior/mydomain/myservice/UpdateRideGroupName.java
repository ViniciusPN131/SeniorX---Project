/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="updateRideGroupName", kind=CommandKind.Action, requestPrimitive="updateRideGroupName", responsePrimitive="updateRideGroupNameResponse")
public interface UpdateRideGroupName extends MessageHandler {
    
    public UpdateRideGroupNameOutput updateRideGroupName(UpdateRideGroupNameInput request);
    
}
