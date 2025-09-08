package br.com.senior.mydomain.myservice.routeschedule;

import br.com.senior.mydomain.myservice.*;
import com.querydsl.jpa.impl.JPADeleteClause;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

class RouteScheduleCustomRepositoryImpl implements RouteScheduleCustomRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Long reservationsByRouteSchedule(UUID routeScheduleId) {
        QReservationEntity reservation = QReservationEntity.reservationEntity;
        QRouteScheduleEntity schedule = QRouteScheduleEntity.routeScheduleEntity;

        return new JPAQuery<>(entityManager)
                .select(reservation.id.count())
                .from(reservation)
                .join(reservation.routeSchedule, schedule)
                .where(schedule.id.eq(routeScheduleId))
                .fetchOne();
    }

    @Override
    @Transactional
    public void deleteAllByRideGroup_Id(UUID rideGroupId) {
        QRouteScheduleEntity qRouteSchedule = QRouteScheduleEntity.routeScheduleEntity;
        QRouteEntity qRoute = QRouteEntity.routeEntity;

        JPAQueryFactory queryFactory = new JPAQueryFactory(entityManager);

        new JPADeleteClause(entityManager, qRouteSchedule)
                .where(qRouteSchedule.route.id.in(
                        queryFactory
                                .select(qRoute.id)
                                .from(qRoute)
                                .where(qRoute.rideGroup.id.eq(rideGroupId))
                ))
                .execute();
    }

    @Override
    public List<RouteScheduleEntity> findRouteScheduleByAppUserId(UUID appUserId) {
        QRouteScheduleEntity qRouteSchedule = QRouteScheduleEntity.routeScheduleEntity;
        QReservationEntity qReservation = QReservationEntity.reservationEntity;

        return new JPAQuery<>(entityManager)
                .select(qRouteSchedule)
                .from(qRouteSchedule)
                .join(qRouteSchedule.reservations, qReservation)
                .where(qReservation.passenger.id.eq(appUserId))
                .fetch();
    }

}
