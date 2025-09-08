package br.com.senior.mydomain.myservice.reservation;

import br.com.senior.mydomain.myservice.ReservationEntity;

import java.util.List;
import java.util.UUID;

interface ReservationCustomRepository {
    //TODO validar e adcionar rota

    //TODO validar e adcionar usuario

    void deleteAllByRideGroup_Id(UUID rideGroupId);

    Long countConfirmedReservationsByRouteScheduleId(UUID routeScheduleId);

    List<ReservationEntity> findByAppUserId(UUID appUserId);

    void deleteAllReservationsByAppUserId(UUID appUserId);
}
