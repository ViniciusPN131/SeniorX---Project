package br.com.senior.mydomain.myservice.route;

import br.com.senior.mydomain.myservice.RouteEntity;

import java.util.List;
import java.util.UUID;

interface RouteCustomRepository {
    Long countConfirmedReservationsByRouteId(UUID routeId);

    List<RouteEntity> findByRouteScheduleId(UUID routeScheduleId);

    void deleteCascadeById(UUID routeId);

    List<RouteEntity> findRouteByAppUserId(UUID appUserId);

    void updateRouteSeats(UUID id, Long newTotalSeats);

    //TODO validar e adicionar endereco

}
