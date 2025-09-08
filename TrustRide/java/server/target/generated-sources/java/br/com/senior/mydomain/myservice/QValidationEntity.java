package br.com.senior.mydomain.myservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QValidationEntity is a Querydsl query type for ValidationEntity
 */
@Generated("com.querydsl.codegen.EntitySerializer")
public class QValidationEntity extends EntityPathBase<ValidationEntity> {

    private static final long serialVersionUID = 330190860L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QValidationEntity validationEntity = new QValidationEntity("validationEntity");

    public final br.com.senior.custom.QCustomEntity _super = new br.com.senior.custom.QCustomEntity(this);

    public final QAppUserEntity appUser;

    //inherited
    public final MapPath<String, Object, SimplePath<Object>> customData = _super.customData;

    public final StringPath documentCode = createString("documentCode");

    public final ComparablePath<java.util.UUID> id = createComparable("id", java.util.UUID.class);

    public final EnumPath<ValidationStatus> status = createEnum("status", ValidationStatus.class);

    public final EnumPath<ValidationType> validation = createEnum("validation", ValidationType.class);

    public final DatePath<java.time.LocalDate> validationDate = createDate("validationDate", java.time.LocalDate.class);

    public QValidationEntity(String variable) {
        this(ValidationEntity.class, forVariable(variable), INITS);
    }

    public QValidationEntity(Path<? extends ValidationEntity> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QValidationEntity(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QValidationEntity(PathMetadata metadata, PathInits inits) {
        this(ValidationEntity.class, metadata, inits);
    }

    public QValidationEntity(Class<? extends ValidationEntity> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.appUser = inits.isInitialized("appUser") ? new QAppUserEntity(forProperty("appUser")) : null;
    }

}

