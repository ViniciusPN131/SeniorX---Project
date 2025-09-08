package br.com.senior.mydomain.myservice.address;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.Address;
import br.com.senior.mydomain.myservice.AddressCrudValidator;
import br.com.senior.mydomain.myservice.AddressEntity;
import br.com.senior.mydomain.myservice.utils.ValidateDocument;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;

@Service
public class AddressCrudValidatorImpl implements AddressCrudValidator {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private ValidateDocument validateDocument;

    @Inject
    private AddressValidationService addressValidationService;

    @Inject
    private AddressService addressService;

    @Override
    public void beforeCreate(AddressEntity entity){
        addressService.validateAddress(entity.getZipCode(), entity.getStreet(), entity.getNeighborhood(), entity.getCity(), entity.getState(), entity.getCountry());
    }

    @Override
    public void beforeUpdate(AddressEntity entity) {
        throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.update_is_impossible_for_address"));
    }

    @Override
    public void beforeDelete(Address.Id id) {
        throw new ServiceException(ErrorCategory.BAD_REQUEST, translationHubApi.getMessage("br.com.senior.my_domain.my_service.delete_is_impossible_for_address"));
    }
}
