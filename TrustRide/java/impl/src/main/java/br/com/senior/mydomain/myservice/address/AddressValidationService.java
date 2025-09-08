package br.com.senior.mydomain.myservice.address;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class AddressValidationService {

    @Inject
    private TranslationHubApi translationHubApi;

    public boolean validateAddress(String cep, String street, String neighborhood,
                                   String city, String state, String country) throws Exception {

        String urlStr = String.format("https://viacep.com.br/ws/%s/json/", cep);
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        if (conn.getResponseCode() != 200) {
            throw new RuntimeException(
                    translationHubApi.getMessage("br.com.senior.my_domain.my_service.error_calling_via_cep") +
                            " " + conn.getResponseCode()
            );
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = in.readLine()) != null) {
            response.append(line);
        }
        in.close();

        JSONObject json = new JSONObject(response.toString());

        String viaStreet = json.optString("logradouro", "").trim();
        String viaNeighborhood = json.optString("bairro", "").trim();
        String viaCity = json.optString("localidade", "").trim();
        String viaState = json.optString("uf", "").trim();
        String viaCountry = "Brasil";

        boolean isValid = normalize(viaStreet).equals(normalize(street)) &&
                normalize(viaNeighborhood).equals(normalize(neighborhood)) &&
                normalize(viaCity).equals(normalize(city)) &&
                normalize(viaState).equals(normalize(state)) &&
                normalize(viaCountry).equals(normalize(country));

        if (isValid) {
            return true;
        }

        String msg = translationHubApi.getFormattedMessage(
                "br.com.senior.my_domain.my_service.address_invalid",
                viaStreet, viaNeighborhood, viaCity, viaState, viaCountry
        );

        throw new ServiceException(ErrorCategory.BAD_REQUEST, msg);
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase();
    }
}
