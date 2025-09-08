package br.com.senior.mydomain.myservice.reservation;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.ReservationEntity;
import br.com.senior.mydomain.myservice.ReservationStatus;
import br.com.senior.mydomain.myservice.RouteEntity;
import br.com.senior.mydomain.myservice.route.RouteService;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class ReservationService {

    @Inject
    private TranslationHubApi translationHubApi;

    @PersistenceContext
    private EntityManager entityManager;

    @Inject
    private ReservationRepository reservationRepository;

    @Inject
    private RouteService routeService;

    public void deleteAllReservationsByRouteSchedule_Id(UUID routeId) {
        reservationRepository.deleteAllByRouteSchedule_Id(routeId);
    }

    @Transactional
    public void validateRservation(String id, ReservationStatus status) {
        ReservationEntity reservationEntity = entityManager.find(ReservationEntity.class, UUID.fromString(id));

        if (reservationEntity == null) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.invalid_id"));
        }
        reservationEntity.setStatus(status);
    }

    public Boolean reservationHasAvailableSeats(UUID routeScheduleId) {
        List<RouteEntity> routes = routeService.findRouteByRouteScheduleId(routeScheduleId);
        Long totalSeats = routes.get(0).getTotalSeats();
        if (totalSeats == null) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.null_route"));
        } else {

            Long inUseSeats = countConfirmedReservationsByRouteScheduleId(routeScheduleId);
            return (totalSeats - inUseSeats) > 0;
        }

    }

    public Long countConfirmedReservationsByRouteScheduleId(UUID routeScheduleId) {
        return reservationRepository.countConfirmedReservationsByRouteScheduleId(routeScheduleId);
    }

    public void deleteAllReservationsByRideGroup_Id(UUID rideGroupId) {
        reservationRepository.deleteAllByRideGroup_Id(rideGroupId);
    }


    public List<ReservationEntity> findReservationByAppUserId(UUID appUserId) {
        return reservationRepository.findByAppUserId(appUserId);
    }

    public void deleteAllReservationsByAppUserId(UUID appUserId) {
        reservationRepository.deleteAllReservationsByAppUserId(appUserId);
    }
}
