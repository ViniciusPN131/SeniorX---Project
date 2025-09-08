package br.com.senior.mydomain.myservice.route;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.AppUser;
import br.com.senior.mydomain.myservice.AppUserEntity;
import br.com.senior.mydomain.myservice.Route;
import br.com.senior.mydomain.myservice.RouteEntity;
import br.com.senior.mydomain.myservice.reservation.ReservationService;
import br.com.senior.mydomain.myservice.user.AppUserService;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

@Service
public class RouteService {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private AppUserService appUserService;

    @Inject
    private RouteRepository routeRepository;

    @Inject
    private ReservationService reservationService;

    public void deleteAllRoutesByRideGroup_Id(UUID rideGroupId) {

        routeRepository.deleteAllByRideGroup_Id(rideGroupId);

    }

    public List<RouteEntity> findRouteByRouteScheduleId(UUID routeScheduleId) {
        return routeRepository.findByRouteScheduleId(routeScheduleId);
    }

    public void deleteCascadeById(UUID routeId) {
        routeRepository.deleteCascadeById(routeId);
    }

    public List<RouteEntity> findRouteByAppUserId(UUID appUserId) {
        return routeRepository.findRouteByAppUserId(appUserId);
    }

    public void deleteById(UUID routeId) {
        routeRepository.deleteById(routeId);
    }

    public Route updateRouteSeats(String routeId, Long newTotalSeats) {
        UUID id;
        try {
            id = UUID.fromString(routeId);
            routeRepository.updateRouteSeats(id, newTotalSeats);
            RouteEntity entity = routeRepository.findById(id)
                    .orElseThrow(() -> new ServiceException(ErrorCategory.OBJECT_NOT_FOUND, translationHubApi.getMessage("br.com.senior.my_domain.my_service.route_not_exists")));
            return new Route(entity.getId().toString(), null, null, null, entity.getDirection(), entity.getTotalSeats(), null, entity.getCreatedAt(), null);
        } catch (Exception e) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, e);
        }
    }
}
