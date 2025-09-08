package br.com.senior.mydomain.myservice.route;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.Route;
import br.com.senior.mydomain.myservice.RouteCrudValidator;
import br.com.senior.mydomain.myservice.RouteEntity;
import br.com.senior.mydomain.myservice.group.RideGroupService;
import br.com.senior.mydomain.myservice.reservation.ReservationService;
import br.com.senior.mydomain.myservice.user.AppUserService;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.UUID;

@Service
public class RouteCrudValidatorImpl implements RouteCrudValidator {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private RouteService routeService;

    @Inject
    private AppUserService appUserService;

    @Inject
    private RideGroupService rideGroupService;

    @Inject
    private ReservationService reservationService;


    @Override
    public void beforeCreate(RouteEntity entity) {

        if (!appUserService.checkIfAppUserHasValidationForDriving(entity.getDriver().getId())) {
            throw new ServiceException(ErrorCategory.FORBIDDEN, translationHubApi.getMessage("br.com.senior.my_domain.my_service.cnh_invalid"));
        }

        if (appUserService.isDriverInRideGroup(entity.getDriver().getId(), entity.getRideGroup().getId()))
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.driver_already_in_route"));

    }

    @Override
    public void beforeUpdate(RouteEntity entity) {
        throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.update_is_impossible_for_route"));
    }

    @Override
    public void beforeDelete(Route.Id id) {
        routeService.deleteCascadeById(UUID.fromString(id.getRouteId()));
    }
}
