/**
 * This is a generated file. DO NOT EDIT ANY CODE HERE, YOUR CHANGES WILL BE LOST.
 */
package br.com.senior.mydomain.myservice;

import br.com.senior.messaging.model.*;

@CommandDescription(name="exportRideGroup", kind=CommandKind.Query, requestPrimitive="exportRideGroup", responsePrimitive="exportRideGroupResponse")
public interface ExportRideGroup extends MessageHandler {
    
    public ExportRideGroupOutput exportRideGroup(ExportRideGroupInput request);
    
}
