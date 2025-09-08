package br.com.senior.mydomain.myservice.user;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.*;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAUpdateClause;

import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

class AppUserCustomRepositoryImpl implements AppUserCustomRepository {

    @Inject
    private TranslationHubApi translationHubApi;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Boolean verifyExistenceById(UUID id) {
        try {
            final QAppUserEntity qAppUser = QAppUserEntity.appUserEntity;
            List<AppUserEntity> user = new JPAQuery<>(entityManager).select(qAppUser)
                    .from(qAppUser)
                    .where(qAppUser.id.eq(id))
                    .fetch();
        } catch (Exception e) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.app_user_not_exists"));
        }
        return true;
    }

    @Override
    public Boolean isPassengerInRouteSchedule(UUID userId, UUID routeScheduleId) {
        final QReservationEntity qReservation = QReservationEntity.reservationEntity;
        final QAppUserEntity qAppUser = QAppUserEntity.appUserEntity;
        final QRouteScheduleEntity qRouteSchedule = QRouteScheduleEntity.routeScheduleEntity;

        Long count;
        try {
            count = new JPAQuery<>(entityManager)
                    .select(qReservation.id.count())
                    .from(qReservation)
                    .join(qReservation.passenger, qAppUser)
                    .join(qReservation.routeSchedule, qRouteSchedule)
                    .where(qAppUser.id.eq(userId)
                            .and(qRouteSchedule.id.eq(routeScheduleId)))
                    .fetchOne();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        if (count != null && count > 1) {
            throw new ServiceException(ErrorCategory.CONFLICT, translationHubApi.getMessage("br.com.senior.my_domain.my_service.user_already_in_schedule"));
        }
        return count != null && count == 1;
    }


    @Override
    public Boolean isDriverInRideGroup(UUID userId, UUID rideGroupId) {
        final QRouteEntity qRoute = QRouteEntity.routeEntity;
        Long count;
        try {
            count = new JPAQuery<>(entityManager)
                    .select(qRoute.id.count())
                    .from(qRoute)
                    .where(qRoute.rideGroup.id.eq(rideGroupId)
                            .and(qRoute.driver.id.eq(userId)))
                    .fetchOne();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        if (count != null && count > 1)
            throw new ServiceException(ErrorCategory.CONFLICT, translationHubApi.getMessage("br.com.senior.my_domain.my_service.driver_already_in_route"));
        return count != null && count == 1;
    }

    @Override
    @Transactional
    public void updateUserEmail(UUID id, String newEmail) {
        QAppUserEntity qAppUser = QAppUserEntity.appUserEntity;

        new JPAUpdateClause(entityManager, qAppUser)
                .set(qAppUser.email, newEmail)
                .where(qAppUser.id.eq(id))
                .execute();
    }
}
