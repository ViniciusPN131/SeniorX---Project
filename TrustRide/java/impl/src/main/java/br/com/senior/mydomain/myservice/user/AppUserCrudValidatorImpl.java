package br.com.senior.mydomain.myservice.user;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.AppUser;
import br.com.senior.mydomain.myservice.AppUserCrudValidator;
import br.com.senior.mydomain.myservice.AppUserEntity;
import br.com.senior.mydomain.myservice.utils.ValidateDocument;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.UUID;

@Service
public class AppUserCrudValidatorImpl implements AppUserCrudValidator {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private ValidateDocument validateDocument;

    @Inject
    private AppUserService appUserService;

    @Override
    public void beforeCreate(AppUserEntity entity) {
        if (!validateDocument.isValidEmail(entity.getEmail()))
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.email_invalid"));

        if (entity.getName().isEmpty() || entity.getName() == null || entity.getName().length() <= 3)
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.name_invalid"));

        if (entity.getPassword().isEmpty() || entity.getPassword() == null || entity.getPassword().length() < 8)
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.password_invalid"));
    }

    @Override
    public void beforeUpdate(AppUserEntity entity) {
        throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.update_is_impossible_for_app_user"));
    }

    @Override
    public void beforeDelete(AppUser.Id id) {
        appUserService.deleteCascadeById(UUID.fromString(id.getAppUserId()));
    }
}
