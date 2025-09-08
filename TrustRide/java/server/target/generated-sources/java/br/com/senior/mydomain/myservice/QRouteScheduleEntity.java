package br.com.senior.mydomain.myservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QRouteScheduleEntity is a Querydsl query type for RouteScheduleEntity
 */
@Generated("com.querydsl.codegen.EntitySerializer")
public class QRouteScheduleEntity extends EntityPathBase<RouteScheduleEntity> {

    private static final long serialVersionUID = -975403085L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QRouteScheduleEntity routeScheduleEntity = new QRouteScheduleEntity("routeScheduleEntity");

    public final br.com.senior.custom.QCustomEntity _super = new br.com.senior.custom.QCustomEntity(this);

    //inherited
    public final MapPath<String, Object, SimplePath<Object>> customData = _super.customData;

    public final EnumPath<DayOfWeek> dayOfWeek = createEnum("dayOfWeek", DayOfWeek.class);

    public final TimePath<java.time.LocalTime> departureTime = createTime("departureTime", java.time.LocalTime.class);

    public final ComparablePath<java.util.UUID> id = createComparable("id", java.util.UUID.class);

    public final ListPath<ReservationEntity, QReservationEntity> reservations = this.<ReservationEntity, QReservationEntity>createList("reservations", ReservationEntity.class, QReservationEntity.class, PathInits.DIRECT2);

    public final QRouteEntity route;

    public QRouteScheduleEntity(String variable) {
        this(RouteScheduleEntity.class, forVariable(variable), INITS);
    }

    public QRouteScheduleEntity(Path<? extends RouteScheduleEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QRouteScheduleEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QRouteScheduleEntity(PathMetadata metadata, PathInits inits) {
        this(RouteScheduleEntity.class, metadata, inits);
    }

    public QRouteScheduleEntity(Class<? extends RouteScheduleEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.route = inits.isInitialized("route") ? new QRouteEntity(forProperty("route"), inits.get("route")) : null;
    }

}

