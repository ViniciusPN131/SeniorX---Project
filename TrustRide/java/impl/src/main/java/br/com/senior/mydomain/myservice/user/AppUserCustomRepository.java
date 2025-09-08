package br.com.senior.mydomain.myservice.user;

import java.util.UUID;

interface AppUserCustomRepository {

    Boolean verifyExistenceById(UUID id);

    Boolean isPassengerInRouteSchedule(UUID userId, UUID routeScheduleId);

    Boolean isDriverInRideGroup(UUID userId, UUID rideGroupId);

    void updateUserEmail(UUID id, String newEmail);
}
