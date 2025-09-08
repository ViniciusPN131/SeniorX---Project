package br.com.senior.mydomain.myservice.address;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.utils.ValidateDocument;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;

@Service
public class AddressService {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private ValidateDocument validateDocument;

    @Inject
    private AddressValidationService addressValidationService;

    public void validateAddress(String zipCode, String street, String neighborhood, String city, String state, String country){
        if (!validateDocument.isValidCEP(zipCode)){
            throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.invalid_zip_code"));
        }
        try {
            addressValidationService.validateAddress(zipCode, street, neighborhood, city, state, country);
        } catch (Exception e) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, e);
        }
    }
}
