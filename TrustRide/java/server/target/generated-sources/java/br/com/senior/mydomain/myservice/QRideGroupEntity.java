package br.com.senior.mydomain.myservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QRideGroupEntity is a Querydsl query type for RideGroupEntity
 */
@Generated("com.querydsl.codegen.EntitySerializer")
public class QRideGroupEntity extends EntityPathBase<RideGroupEntity> {

    private static final long serialVersionUID = 274063066L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QRideGroupEntity rideGroupEntity = new QRideGroupEntity("rideGroupEntity");

    public final br.com.senior.custom.QCustomEntity _super = new br.com.senior.custom.QCustomEntity(this);

    public final QAppUserEntity admin;

    public final SetPath<AppUserEntity, QAppUserEntity> appUsers = this.<AppUserEntity, QAppUserEntity>createSet("appUsers", AppUserEntity.class, QAppUserEntity.class, PathInits.DIRECT2);

    //inherited
    public final MapPath<String, Object, SimplePath<Object>> customData = _super.customData;

    public final QAddressEntity destination;

    public final ComparablePath<java.util.UUID> id = createComparable("id", java.util.UUID.class);

    public final StringPath name = createString("name");

    public final ListPath<RouteEntity, QRouteEntity> routes = this.<RouteEntity, QRouteEntity>createList("routes", RouteEntity.class, QRouteEntity.class, PathInits.DIRECT2);

    public QRideGroupEntity(String variable) {
        this(RideGroupEntity.class, forVariable(variable), INITS);
    }

    public QRideGroupEntity(Path<? extends RideGroupEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QRideGroupEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QRideGroupEntity(PathMetadata metadata, PathInits inits) {
        this(RideGroupEntity.class, metadata, inits);
    }

    public QRideGroupEntity(Class<? extends RideGroupEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.admin = inits.isInitialized("admin") ? new QAppUserEntity(forProperty("admin")) : null;
        this.destination = inits.isInitialized("destination") ? new QAddressEntity(forProperty("destination")) : null;
    }

}

