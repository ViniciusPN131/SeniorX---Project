package br.com.senior.mydomain.myservice.validation;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.Validation;
import br.com.senior.mydomain.myservice.ValidationCrudValidator;
import br.com.senior.mydomain.myservice.ValidationEntity;
import br.com.senior.mydomain.myservice.ValidationStatus;
import br.com.senior.mydomain.myservice.user.AppUserService;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;

@Service
public class ValidationCrudValidatorImpl implements ValidationCrudValidator {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private AppUserService appUserService;

    @Inject
    private ValidationService validationService;

    @Override
    public void beforeCreate(ValidationEntity entity) {
        if (entity.getAppUser() == null) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.app_user_required"));
        }
        if (!appUserService.verifyUserExistenceById(entity.getAppUser().getId())) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.app_user_not_exists"));
        }
        if (entity.getDocumentCode().isEmpty() || entity.getDocumentCode() == null) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.document_code_required"));
        }
        if (!validationService.codeValidate(entity.getDocumentCode(), entity.getValidation())) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.document_code_invalid"));
        }
        entity.setStatus(ValidationStatus.PENDING);
    }

    @Override
    public void beforeUpdate(ValidationEntity entity) {
        throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.update_is_impossible_for_validation"));
//        entity.setStatus(ValidationStatus.PENDING);
//        if (entity.getDocumentCode().isEmpty() || entity.getDocumentCode() == null) {
//            throw new ServiceException(ErrorCategory.BAD_REQUEST, "documentCode is required");
//        }
//        if (!validationService.codeValidate(entity.getDocumentCode(), entity.getValidation())) {
//            throw new ServiceException(ErrorCategory.BAD_REQUEST, "documentCode is invalid");
//        }
    }

    @Override
    public void beforeDelete(Validation.Id id) {

    }
}
