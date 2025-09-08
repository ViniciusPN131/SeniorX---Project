package br.com.senior.mydomain.myservice.route;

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

class RouteCustomRepositoryImpl implements RouteCustomRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Long countConfirmedReservationsByRouteId(UUID routeId) {
        QReservationEntity qReservation = QReservationEntity.reservationEntity;
        QRouteScheduleEntity qRouteSchedule = QRouteScheduleEntity.routeScheduleEntity;

        return new JPAQuery<>(entityManager)
                .select(qReservation.id.count())
                .from(qReservation)
                .join(qReservation.routeSchedule, qRouteSchedule)
                .where(qRouteSchedule.route.id.eq(routeId)
                        .and(qReservation.status.eq(ReservationStatus.CONFIRMED)))
                .fetchOne();
    }



    @Override
    public List<RouteEntity> findByRouteScheduleId(UUID routeScheduleId) {
        QRouteEntity qRoute = QRouteEntity.routeEntity;
        QRouteScheduleEntity qSchedule = QRouteScheduleEntity.routeScheduleEntity;

        return new JPAQuery<>(entityManager)
                .select(qRoute)
                .from(qRoute)
                .join(qRoute.routeSchedules, qSchedule)
                .where(qSchedule.id.eq(routeScheduleId))
                .fetch();
    }

    @Override
    @Transactional
    public void deleteCascadeById(UUID routeId) {
        QReservationEntity qReservation = QReservationEntity.reservationEntity;
        QRouteScheduleEntity qRouteSchedule = QRouteScheduleEntity.routeScheduleEntity;

        JPAQueryFactory queryFactory = new JPAQueryFactory(entityManager);

        // Deletar reservations
        new JPADeleteClause(entityManager, qReservation)
                .where(qReservation.routeSchedule.id.in(
                        queryFactory
                                .select(qRouteSchedule.id)
                                .from(qRouteSchedule)
                                .where(qRouteSchedule.route.id.eq(routeId))
                ))
                .execute();

        // Deletar routeSchedules
        new JPADeleteClause(entityManager, qRouteSchedule)
                .where(qRouteSchedule.route.id.eq(routeId))
                .execute();
    }

    @Override
    public List<RouteEntity> findRouteByAppUserId(UUID appUserId) {
        QRouteEntity qRoute = QRouteEntity.routeEntity;

        return new JPAQuery<>(entityManager)
                .select(qRoute)
                .from(qRoute)
                .where(qRoute.driver.id.eq(appUserId))
                .fetch();
    }

    @Override
    @Transactional
    public void updateRouteSeats(UUID id, Long newTotalSeats) {
        QRouteEntity qRoute = QRouteEntity.routeEntity;

        new JPAUpdateClause(entityManager, qRoute)
                .set(qRoute.totalSeats, newTotalSeats)
                .where(qRoute.id.eq(id))
                .execute();
    }
}
