package br.com.senior.mydomain.myservice.group;

import br.com.senior.messaging.model.HandlerImpl;
import br.com.senior.mydomain.myservice.UpdateRideGroupName;
import br.com.senior.mydomain.myservice.UpdateRideGroupNameInput;
import br.com.senior.mydomain.myservice.UpdateRideGroupNameOutput;

import javax.inject.Inject;

@HandlerImpl
public class UpdateRideGroupNameHandlerImpl implements UpdateRideGroupName {

    @Inject
    private RideGroupService rideGroupService;

    @Override
    public UpdateRideGroupNameOutput updateRideGroupName(UpdateRideGroupNameInput request) {
        UpdateRideGroupNameOutput output = new UpdateRideGroupNameOutput();
        output.newRideGroup = rideGroupService.updateRideGroupName(request.rideGroupId, request.newName);
        return output;
    }
}
