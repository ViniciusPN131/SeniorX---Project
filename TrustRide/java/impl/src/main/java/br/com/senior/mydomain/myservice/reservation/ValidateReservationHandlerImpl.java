package br.com.senior.mydomain.myservice.reservation;

import br.com.senior.messaging.model.HandlerImpl;
import br.com.senior.mydomain.myservice.ValidateReservation;
import br.com.senior.mydomain.myservice.ValidateReservationInput;
import br.com.senior.mydomain.myservice.ValidateReservationOutput;
import br.com.senior.platform.translationhub.api.TranslationHubApi;

import javax.inject.Inject;

@HandlerImpl
public class ValidateReservationHandlerImpl implements ValidateReservation {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private ReservationService reservationService;

    @Override
    public ValidateReservationOutput validateReservation(ValidateReservationInput request) {
        ValidateReservationOutput output = new ValidateReservationOutput();
        reservationService.validateRservation(request.id, request.status);
        output.answer = translationHubApi.getMessage("br.com.senior.my_domain.my_service.reservation_performed");
        return output;
    }
}
