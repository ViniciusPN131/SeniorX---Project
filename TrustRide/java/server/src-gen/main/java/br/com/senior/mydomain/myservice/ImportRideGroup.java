/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="importRideGroup", kind=CommandKind.Action, requestPrimitive="importRideGroup", responsePrimitive="importRideGroupResponse")
public interface ImportRideGroup extends MessageHandler {
    
    public ImportRideGroupOutput importRideGroup(ImportRideGroupInput request);
    
}
