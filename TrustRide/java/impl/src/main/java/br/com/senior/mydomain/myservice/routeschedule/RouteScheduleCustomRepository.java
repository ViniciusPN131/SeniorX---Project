package br.com.senior.mydomain.myservice.routeschedule;

import br.com.senior.mydomain.myservice.RouteSchedule;
import br.com.senior.mydomain.myservice.RouteScheduleEntity;

import java.util.List;
import java.util.UUID;

interface RouteScheduleCustomRepository {

    //TODO validar e adicionar rota
    void deleteAllByRideGroup_Id(UUID rideGroupId);

    List<RouteScheduleEntity> findRouteScheduleByAppUserId(UUID appUserId);
}
