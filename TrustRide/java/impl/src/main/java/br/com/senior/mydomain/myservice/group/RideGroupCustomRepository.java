package br.com.senior.mydomain.myservice.group;

import br.com.senior.mydomain.myservice.RideGroupEntity;

import java.util.List;
import java.util.UUID;

interface RideGroupCustomRepository {

    //TODO validar e adicionar endereco
    //TODO validar e adicionar admin

    List<RideGroupEntity> findGroupByRouteScheduleId(UUID routeScheduleId);

    void deleteCascadeById(UUID rideGroupId);

    List<RideGroupEntity> findRideGroupByAppUserId(UUID appUserId);

    void updateRideGroupName(UUID id, String newName);
}
