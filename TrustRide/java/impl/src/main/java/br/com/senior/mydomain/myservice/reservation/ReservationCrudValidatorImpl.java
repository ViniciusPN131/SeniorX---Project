package br.com.senior.mydomain.myservice.reservation;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.Reservation;
import br.com.senior.mydomain.myservice.ReservationCrudValidator;
import br.com.senior.mydomain.myservice.ReservationEntity;
import br.com.senior.mydomain.myservice.ReservationStatus;
import br.com.senior.mydomain.myservice.group.RideGroupService;
import br.com.senior.mydomain.myservice.user.AppUserService;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;

@Service
public class ReservationCrudValidatorImpl implements ReservationCrudValidator {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private AppUserService appUserService;

    @Inject
    private RideGroupService rideGroupService;

    @Inject
    private ReservationService reservationService;

    @Override
    public void beforeCreate(ReservationEntity entity) {
        if (entity.getPassenger().getId().equals(entity.getRouteSchedule().getRoute().getDriver().getId())) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.driver_cant_be_passenger"));
        }

        if (!reservationService.reservationHasAvailableSeats(entity.getRouteSchedule().getId()))
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.no_available_seats"));
        if (!appUserService.checkIfTheAppUserHasBoardingValidation(entity.getPassenger().getId())) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.passenger_dont_have_validation"));
        }
        if (appUserService.isPassengerInRouteSchedule(entity.getPassenger().getId(), entity.getRouteSchedule().getId())) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.passenger_already_in_route_schedule"));
        }
        entity.setStatus(ReservationStatus.PENDING);
    }

    @Override
    public void beforeUpdate(ReservationEntity entity) {
        throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.update_is_impossible_for_reservation"));
    }

    @Override
    public void beforeDelete(Reservation.Id id) {

    }
}
