package br.com.senior.mydomain.myservice.validation;

import br.com.senior.mydomain.myservice.QAppUserEntity;
import br.com.senior.mydomain.myservice.QValidationEntity;
import br.com.senior.mydomain.myservice.ValidationEntity;
import com.querydsl.jpa.impl.JPADeleteClause;
import com.querydsl.jpa.impl.JPAQuery;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;

class ValidationCustomRepositoryImpl implements ValidationCustomRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<ValidationEntity> findByAppUserId(UUID app_user) {
        final QValidationEntity qValidation = QValidationEntity.validationEntity;

        try {
            return new JPAQuery<>(entityManager).select(qValidation)
                    .from(qValidation)
                    .where(qValidation.appUser.id.eq(app_user))
                    .fetch();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    @Transactional
    public void deleteAllValidationByAppUserId(UUID appUserId) {
        QValidationEntity qValidation = QValidationEntity.validationEntity;

        new JPADeleteClause(entityManager, qValidation)
                .where(qValidation.appUser.id.eq(appUserId))
                .execute();
    }

}
