package br.com.senior.mydomain.myservice.validation;

import br.com.senior.messaging.model.HandlerImpl;
import br.com.senior.mydomain.myservice.FindValidationByUserId;
import br.com.senior.mydomain.myservice.FindValidationByUserIdInput;
import br.com.senior.mydomain.myservice.FindValidationByUserIdOutput;

import javax.inject.Inject;

@HandlerImpl
public class findValidationByUserIdHandlerImpl implements FindValidationByUserId {

    @Inject
    private ValidationService validationService;

    @Override
    public FindValidationByUserIdOutput findValidationByUserId(FindValidationByUserIdInput request) {

        return new FindValidationByUserIdOutput(validationService.findValidationByUserId(request.userId));
    }
}
