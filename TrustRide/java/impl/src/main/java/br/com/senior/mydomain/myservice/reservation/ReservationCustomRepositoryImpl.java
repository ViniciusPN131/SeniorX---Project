package br.com.senior.mydomain.myservice.reservation;

import br.com.senior.mydomain.myservice.*;
import com.querydsl.jpa.impl.JPADeleteClause;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

class ReservationCustomRepositoryImpl implements ReservationCustomRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void deleteAllByRideGroup_Id(UUID rideGroupId) {
        QReservationEntity qReservation = QReservationEntity.reservationEntity;
        QRouteScheduleEntity qRouteSchedule = QRouteScheduleEntity.routeScheduleEntity;
        QRouteEntity qRoute = QRouteEntity.routeEntity;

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

//        // 2. Deletar routeSchedules
//        new JPADeleteClause(entityManager, qRouteSchedule)
//                .where(qRouteSchedule.route.id.in(
//                        queryFactory
//                                .select(qRoute.id)
//                                .from(qRoute)
//                                .where(qRoute.rideGroup.id.eq(rideGroupId))
//                ))
//                .execute();
//
//        // 3. Deletar routes
//        new JPADeleteClause(entityManager, qRoute)
//                .where(qRoute.rideGroup.id.eq(rideGroupId))
//                .execute();
    }



    @Override
    public Long countConfirmedReservationsByRouteScheduleId(UUID routeScheduleId) {
        QReservationEntity qReservation = QReservationEntity.reservationEntity;

        return new JPAQuery<>(entityManager)
                .select(qReservation.id.count())
                .from(qReservation)
                .where(qReservation.routeSchedule.id.eq(routeScheduleId)
                        .and(qReservation.status.eq(ReservationStatus.CONFIRMED)))
                .fetchOne();
    }

    @Override
    public List<ReservationEntity> findByAppUserId(UUID appUserId) {
        return List.of();
    }

    @Override
    @Transactional
    public void deleteAllReservationsByAppUserId(UUID appUserId) {
        QReservationEntity qReservation = QReservationEntity.reservationEntity;

        new JPADeleteClause(entityManager, qReservation)
                .where(qReservation.passenger.id.eq(appUserId))
                .execute();
    }



}
