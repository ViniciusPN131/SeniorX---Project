package br.com.senior.mydomain.myservice.validation;

import br.com.senior.messaging.model.HandlerImpl;
import br.com.senior.mydomain.myservice.ValidateValidation;
import br.com.senior.mydomain.myservice.ValidateValidationInput;
import br.com.senior.mydomain.myservice.ValidateValidationOutput;
import br.com.senior.platform.translationhub.api.TranslationHubApi;

import javax.inject.Inject;

@HandlerImpl
public class ValidateValidationHandlerImpl implements ValidateValidation {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private ValidationService validationService;


    @Override
    public ValidateValidationOutput validateValidation(ValidateValidationInput request) {
        validationService.validationStatus(request.id, request.status);
        return new ValidateValidationOutput(translationHubApi.getMessage("br.com.senior.my_domain.my_service.validation_performed"));
    }
}
