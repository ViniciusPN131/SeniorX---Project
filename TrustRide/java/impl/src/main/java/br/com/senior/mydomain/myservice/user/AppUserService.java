package br.com.senior.mydomain.myservice.user;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.*;
import br.com.senior.mydomain.myservice.group.RideGroupService;
import br.com.senior.mydomain.myservice.reservation.ReservationService;
import br.com.senior.mydomain.myservice.route.RouteService;
import br.com.senior.mydomain.myservice.routeschedule.RouteScheduleService;
import br.com.senior.mydomain.myservice.validation.ValidationService;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

@Service
public class AppUserService {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private AppUserRepository appUserRepository;

    @Inject
    private RideGroupService rideGroupService;

    @Inject
    private RouteService routeService;

    @Inject
    private RouteScheduleService routeScheduleService;

    @Inject
    private ReservationService reservationService;

    @Inject
    private ValidationService validationService;

    @Inject
    private AppUserService appUserService;

    public Boolean verifyUserExistenceById(UUID id) {
        return appUserRepository.verifyExistenceById(id);
    }

    public AppUserEntity getAppUserEntity(UUID id) {
        if (!verifyUserExistenceById(id)) throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.invalid_id"));
        return appUserRepository.findById(id).get();
    }

    public Boolean appUserHasValidDocumentForDriving(UUID appUserId) {
        List<ValidationEntity> validations = validationService.findValidationByAppUserId(appUserId);
        for (ValidationEntity v : validations) {
            if (v.getValidation() == ValidationType.CNH && v.getStatus() == ValidationStatus.APPROVED) {
                return true;
            }
        }
        return false;
    }

    public Boolean checkIfTheAppUserHasBoardingValidation(UUID id) {
        List<ValidationEntity> validations = validationService.findValidationByAppUserId(id);
        for (ValidationEntity v : validations) {
            if (v.getValidation() == ValidationType.CPF && v.getStatus() == ValidationStatus.APPROVED) {
                return true;
            }
        }
        return false;
    }

    public boolean isPassengerInRouteSchedule(UUID passengerId, UUID routeScheduleId) {

        return appUserRepository.isPassengerInRouteSchedule(passengerId, routeScheduleId);

    }

    public boolean isDriverInRideGroup(UUID driverId, UUID rideGroupId) {

        return appUserRepository.isDriverInRideGroup(driverId, rideGroupId);

    }

    public Boolean checkIfAppUserHasValidationForDriving(UUID id) {
        return appUserService.appUserHasValidDocumentForDriving(id);
    }

    public void deleteCascadeById(UUID appUserId) {
        for (RideGroupEntity r : rideGroupService.findRideGroupByAppUserId(appUserId)){
            rideGroupService.deleteCascadeById(r.getId());
            rideGroupService.deleteById(r.getId());
        }
        for (RouteEntity r :routeService.findRouteByAppUserId(appUserId)){
            routeService.deleteCascadeById(r.getId());
            routeService.deleteById(r.getId());
        }
        for (RouteScheduleEntity r :routeScheduleService.findRouteScheduleByAppUserId(appUserId)){
            routeScheduleService.deleteCascadeById(r.getId());
            routeScheduleService.deleteById(r.getId());
        }
        reservationService.deleteAllReservationsByAppUserId(appUserId);
        validationService.deleteAllValidationByAppUserId(appUserId);
    }

    public AppUser updateUserEmail(String appUserId, String newEmail) {
        UUID id;
        try {
            id = UUID.fromString(appUserId);
            appUserRepository.updateUserEmail(id, newEmail);
            AppUserEntity entity = appUserRepository.findById(id)
                    .orElseThrow(() -> new ServiceException(ErrorCategory.OBJECT_NOT_FOUND, translationHubApi.getMessage("br.com.senior.my_domain.my_service.app_user_not_exists")));
            return new AppUser(entity.getId().toString(), entity.getName(), entity.getEmail(), entity.getPassword(), null,null, null, null, null);
        } catch (Exception e) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, e);
        }
    }
}
