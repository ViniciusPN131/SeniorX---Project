package br.com.senior.mydomain.myservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QAppUserEntity is a Querydsl query type for AppUserEntity
 */
@Generated("com.querydsl.codegen.EntitySerializer")
public class QAppUserEntity extends EntityPathBase<AppUserEntity> {

    private static final long serialVersionUID = 975717439L;

    public static final QAppUserEntity appUserEntity = new QAppUserEntity("appUserEntity");

    public final br.com.senior.custom.QCustomEntity _super = new br.com.senior.custom.QCustomEntity(this);

    //inherited
    public final MapPath<String, Object, SimplePath<Object>> customData = _super.customData;

    public final ListPath<ValidationEntity, QValidationEntity> documents = this.<ValidationEntity, QValidationEntity>createList("documents", ValidationEntity.class, QValidationEntity.class, PathInits.DIRECT2);

    public final StringPath email = createString("email");

    public final ComparablePath<java.util.UUID> id = createComparable("id", java.util.UUID.class);

    public final StringPath name = createString("name");

    public final StringPath password = createString("password");

    public final ListPath<ReservationEntity, QReservationEntity> reservations = this.<ReservationEntity, QReservationEntity>createList("reservations", ReservationEntity.class, QReservationEntity.class, PathInits.DIRECT2);

    public final SetPath<RideGroupEntity, QRideGroupEntity> rideGroups = this.<RideGroupEntity, QRideGroupEntity>createSet("rideGroups", RideGroupEntity.class, QRideGroupEntity.class, PathInits.DIRECT2);

    public final ListPath<RouteEntity, QRouteEntity> routes = this.<RouteEntity, QRouteEntity>createList("routes", RouteEntity.class, QRouteEntity.class, PathInits.DIRECT2);

    public QAppUserEntity(String variable) {
        super(AppUserEntity.class, forVariable(variable));
    }

    public QAppUserEntity(Path<? extends AppUserEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAppUserEntity(PathMetadata metadata) {
        super(AppUserEntity.class, metadata);
    }

}

