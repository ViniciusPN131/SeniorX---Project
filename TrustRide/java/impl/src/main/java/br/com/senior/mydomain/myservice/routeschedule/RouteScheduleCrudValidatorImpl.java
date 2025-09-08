package br.com.senior.mydomain.myservice.routeschedule;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.RouteSchedule;
import br.com.senior.mydomain.myservice.RouteScheduleCrudValidator;
import br.com.senior.mydomain.myservice.RouteScheduleEntity;
import br.com.senior.mydomain.myservice.reservation.ReservationService;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.UUID;

@Service
public class RouteScheduleCrudValidatorImpl implements RouteScheduleCrudValidator {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private ReservationService reservationService;

    @Inject
    private RouteScheduleService routeScheduleService;

    @Override
    public void beforeCreate(RouteScheduleEntity entity) {
        if (routeScheduleService.routeScheduleAlreadyExists(entity.getRoute(), entity.getDayOfWeek(), entity.getDepartureTime())){
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.route_schedule_already_exists"));
        }
    }

    @Override
    public void beforeUpdate(RouteScheduleEntity entity) {
        throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.update_is_impossible_for_route_schedule"));
    }

    @Override
    public void beforeDelete(RouteSchedule.Id id) {
        reservationService.deleteAllReservationsByRouteSchedule_Id(UUID.fromString(id.getRouteScheduleId()));
    }
}
