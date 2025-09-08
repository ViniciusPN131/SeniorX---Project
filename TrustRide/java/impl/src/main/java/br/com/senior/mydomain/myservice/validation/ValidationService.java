package br.com.senior.mydomain.myservice.validation;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.*;
import br.com.senior.mydomain.myservice.utils.ValidateDocument;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ValidationService {

    @Inject
    private TranslationHubApi translationHubApi;

    @PersistenceContext
    private EntityManager entityManager;

    @Inject
    private ValidateDocument validateDocument;

    @Inject
    private ValidationRepository validationRepository;

    @Transactional
    public void validationStatus(String id, ValidationStatus status) {
        ValidationEntity validationEntity = entityManager.find(ValidationEntity.class, UUID.fromString(id));

        if (validationEntity == null) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.invalid_id"));
        }
        validationEntity.setStatus(status);
    }

    public boolean codeValidate(String documentCode, ValidationType validation) {
        if (documentCode == null || documentCode.isBlank()) {
            return false;
        }

        switch (validation) {
            case CPF:
                return validateDocument.isValidCPF(documentCode);

            case CNH:
                return validateDocument.isValidCNH(documentCode);

            default:
                return false;
        }
    }

    public List<ValidationEntity> findValidationByAppUserId(UUID id) {
        return validationRepository.findByAppUserId(id);
    }

    public void deleteAllValidationByAppUserId(UUID appUserId) {
        validationRepository.deleteAllValidationByAppUserId(appUserId);
    }

    public List<Validation> findValidationByUserId(String userId) {
        UUID userUuid = UUID.fromString(userId);
        List<ValidationEntity> validations = validationRepository.findByAppUserId(userUuid);
        return validations.stream()
                .map(v -> new Validation(
                        v.getId().toString(),
                        null,
                        v.getValidation(),
                        v.getDocumentCode(),
                        v.getStatus(),
                        v.getValidationDate(),
                        null))
                .collect(Collectors.toList());
    }
}
