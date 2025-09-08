package br.com.senior.mydomain.myservice.group;

import br.com.senior.mydomain.myservice.*;
import com.querydsl.jpa.impl.JPADeleteClause;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.querydsl.jpa.impl.JPAUpdateClause;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

class RideGroupCustomRepositoryImpl implements RideGroupCustomRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<RideGroupEntity> findGroupByRouteScheduleId(UUID routeScheduleId) {
        final QRideGroupEntity qRideGroup = QRideGroupEntity.rideGroupEntity;
        final QRouteScheduleEntity qRouteSchedule = QRouteScheduleEntity.routeScheduleEntity;
        final QRouteEntity qRoute = QRouteEntity.routeEntity;

        return new JPAQuery<>(entityManager)
                .select(qRideGroup)
                .from(qRideGroup)
                // Join da rota com o grupo
                .join(qRoute).on(qRoute.rideGroup.eq(qRideGroup))
                .join(qRouteSchedule).on(qRouteSchedule.route.eq(qRoute))
                // Filtra pelo ID da rota
                .where(qRouteSchedule.id.eq(routeScheduleId))
                .fetch();

    }

    @Override
    @Transactional
    public void deleteCascadeById(UUID rideGroupId) {
        QReservationEntity qReservation = QReservationEntity.reservationEntity;
        QRouteScheduleEntity qRouteSchedule = QRouteScheduleEntity.routeScheduleEntity;
        QRouteEntity qRoute = QRouteEntity.routeEntity;
        QRideGroupEntity qRideGroup = QRideGroupEntity.rideGroupEntity;

        JPAQueryFactory queryFactory = new JPAQueryFactory(entityManager);

        // 1. Deletar reservations
        new JPADeleteClause(entityManager, qReservation)
                .where(qReservation.routeSchedule.id.in(
                        queryFactory
                                .select(qRouteSchedule.id)
                                .from(qRouteSchedule)
                                .join(qRouteSchedule.route, qRoute)
                                .where(qRoute.rideGroup.id.eq(rideGroupId))
                ))
                .execute();

        // 2. Deletar routeSchedules
        new JPADeleteClause(entityManager, qRouteSchedule)
                .where(qRouteSchedule.route.id.in(
                        queryFactory
                                .select(qRoute.id)
                                .from(qRoute)
                                .where(qRoute.rideGroup.id.eq(rideGroupId))
                ))
                .execute();

        // 3. Deletar routes
        new JPADeleteClause(entityManager, qRoute)
                .where(qRoute.rideGroup.id.eq(rideGroupId))
                .execute();
    }

    @Override
    public List<RideGroupEntity> findRideGroupByAppUserId(UUID appUserId) {
        QRideGroupEntity qRideGroup = QRideGroupEntity.rideGroupEntity;
        QAppUserEntity qAppUser = QAppUserEntity.appUserEntity;

        return new JPAQuery<>(entityManager)
                .select(qRideGroup)
                .from(qRideGroup)
                .join(qRideGroup.admin, qAppUser)
                .where(qAppUser.id.eq(appUserId))
                .fetch();
    }

    @Override
    @Transactional
    public void updateRideGroupName(UUID id, String newName) {
        QRideGroupEntity qRideGroup = QRideGroupEntity.rideGroupEntity;

        new JPAUpdateClause(entityManager, qRideGroup)
                .set(qRideGroup.name, newName)
                .where(qRideGroup.id.eq(id))
                .execute();
    }

}



