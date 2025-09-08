package br.com.senior.mydomain.myservice.user;

import br.com.senior.messaging.model.HandlerImpl;
import br.com.senior.mydomain.myservice.UpdateUserEmail;
import br.com.senior.mydomain.myservice.UpdateUserEmailInput;
import br.com.senior.mydomain.myservice.UpdateUserEmailOutput;

import javax.inject.Inject;

@HandlerImpl
public class UpdateUserEmailHandlerImpl implements UpdateUserEmail {

    @Inject
    private AppUserService appUserService;

    @Override
    public UpdateUserEmailOutput updateUserEmail(UpdateUserEmailInput request) {
        UpdateUserEmailOutput output = new UpdateUserEmailOutput();
        output.newAppUser = appUserService.updateUserEmail(request.appUserId, request.newEmail);
        return output;
    }
}
