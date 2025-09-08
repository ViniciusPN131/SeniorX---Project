package br.com.senior.mydomain.myservice.group;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.RideGroup;
import br.com.senior.mydomain.myservice.RideGroupCrudValidator;
import br.com.senior.mydomain.myservice.RideGroupEntity;
import br.com.senior.mydomain.myservice.reservation.ReservationService;
import br.com.senior.mydomain.myservice.route.RouteService;
import br.com.senior.mydomain.myservice.routeschedule.RouteScheduleService;
import br.com.senior.mydomain.myservice.user.AppUserService;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.UUID;

@Service
public class RideGroupCrudValidatorImpl implements RideGroupCrudValidator {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private RouteService routeService;

    @Inject
    private AppUserService appUserService;

    @Inject
    private ReservationService reservationService;

    @Inject
    private RouteScheduleService routeScheduleService;

    @Inject
    private RideGroupService rideGroupService;

    @Override
    public void beforeCreate(RideGroupEntity entity) {
        if (!appUserService.checkIfTheAppUserHasBoardingValidation(entity.getAdmin().getId())){
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.needs_to_validate_cpf"));
        }
        if (entity.getName().isEmpty()||entity.getName()==null) throw  new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.name_invalid"));
    }

    @Override
    public void beforeUpdate(RideGroupEntity entity) {
        throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.update_is_impossible_for_ride_group"));
    }

    @Override
    public void beforeDelete(RideGroup.Id id) {
        rideGroupService.deleteCascadeById(UUID.fromString(id.getRideGroupId()));
    }
}
