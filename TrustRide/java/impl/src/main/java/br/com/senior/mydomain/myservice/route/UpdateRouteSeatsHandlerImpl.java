package br.com.senior.mydomain.myservice.route;

import br.com.senior.messaging.model.HandlerImpl;
import br.com.senior.mydomain.myservice.UpdateRouteSeats;
import br.com.senior.mydomain.myservice.UpdateRouteSeatsInput;
import br.com.senior.mydomain.myservice.UpdateRouteSeatsOutput;

import javax.inject.Inject;

@HandlerImpl
public class UpdateRouteSeatsHandlerImpl implements UpdateRouteSeats {

    @Inject
    private RouteService routeService;

    @Override
    public UpdateRouteSeatsOutput updateRouteSeats(UpdateRouteSeatsInput request) {
        UpdateRouteSeatsOutput output = new UpdateRouteSeatsOutput();
        output.newRoute = routeService.updateRouteSeats(request.routeId, request.newTotalSeats);
        return output;
    }
}
