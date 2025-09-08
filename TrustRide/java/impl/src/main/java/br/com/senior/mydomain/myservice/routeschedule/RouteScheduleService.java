package br.com.senior.mydomain.myservice.routeschedule;

import br.com.senior.mydomain.myservice.DayOfWeek;
import br.com.senior.mydomain.myservice.RouteEntity;
import br.com.senior.mydomain.myservice.RouteSchedule;
import br.com.senior.mydomain.myservice.RouteScheduleEntity;
import br.com.senior.mydomain.myservice.reservation.ReservationService;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
public class RouteScheduleService {

    @Inject
    private RouteScheduleRepository routeScheduleRepository;

    @Inject
    private ReservationService reservationService;


    public void deleteAllRouteScheduleByRoute_Id(UUID routeId) {
        routeScheduleRepository.deleteAllByRoute_Id(routeId);
    }

    public boolean routeScheduleAlreadyExists(RouteEntity route, DayOfWeek dayOfWeek, LocalTime departureTime) {
        List<RouteScheduleEntity> schedules = routeScheduleRepository.findByRoute(route);
        for (RouteScheduleEntity s : schedules){
            if (s.getDayOfWeek().equals(dayOfWeek)&&s.getDepartureTime().equals(departureTime)) return true;
        }
        return false;
    }

    public void deleteAllRouteScheduleByRideGroup_Id(UUID rideGroupId) {
        routeScheduleRepository.deleteAllByRideGroup_Id(rideGroupId);
    }

    public List<RouteScheduleEntity> findRouteScheduleByAppUserId(UUID appUserId) {
        return routeScheduleRepository.findRouteScheduleByAppUserId(appUserId);
    }

    public void deleteCascadeById(UUID routeScheduleId) {
        reservationService.deleteAllReservationsByRouteSchedule_Id(routeScheduleId);
    }

    public void deleteById(UUID routeScheduleId) {
        routeScheduleRepository.deleteById(routeScheduleId);
    }
}
