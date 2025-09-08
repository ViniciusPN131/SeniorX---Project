package br.com.senior.mydomain.myservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QRouteEntity is a Querydsl query type for RouteEntity
 */
@Generated("com.querydsl.codegen.EntitySerializer")
public class QRouteEntity extends EntityPathBase<RouteEntity> {

    private static final long serialVersionUID = 1635385148L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QRouteEntity routeEntity = new QRouteEntity("routeEntity");

    public final br.com.senior.custom.QCustomEntity _super = new br.com.senior.custom.QCustomEntity(this);

    public final DateTimePath<java.time.Instant> createdAt = createDateTime("createdAt", java.time.Instant.class);

    //inherited
    public final MapPath<String, Object, SimplePath<Object>> customData = _super.customData;

    public final EnumPath<Direction> direction = createEnum("direction", Direction.class);

    public final QAppUserEntity driver;

    public final ComparablePath<java.util.UUID> id = createComparable("id", java.util.UUID.class);

    public final QAddressEntity origin;

    public final QRideGroupEntity rideGroup;

    public final ListPath<RouteScheduleEntity, QRouteScheduleEntity> routeSchedules = this.<RouteScheduleEntity, QRouteScheduleEntity>createList("routeSchedules", RouteScheduleEntity.class, QRouteScheduleEntity.class, PathInits.DIRECT2);

    public final NumberPath<Long> totalSeats = createNumber("totalSeats", Long.class);

    public QRouteEntity(String variable) {
        this(RouteEntity.class, forVariable(variable), INITS);
    }

    public QRouteEntity(Path<? extends RouteEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QRouteEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QRouteEntity(PathMetadata metadata, PathInits inits) {
        this(RouteEntity.class, metadata, inits);
    }

    public QRouteEntity(Class<? extends RouteEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.driver = inits.isInitialized("driver") ? new QAppUserEntity(forProperty("driver")) : null;
        this.origin = inits.isInitialized("origin") ? new QAddressEntity(forProperty("origin")) : null;
        this.rideGroup = inits.isInitialized("rideGroup") ? new QRideGroupEntity(forProperty("rideGroup"), inits.get("rideGroup")) : null;
    }

}

