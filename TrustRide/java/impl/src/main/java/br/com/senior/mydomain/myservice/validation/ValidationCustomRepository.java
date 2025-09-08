package br.com.senior.mydomain.myservice.validation;

import br.com.senior.mydomain.myservice.ValidationEntity;

import java.util.List;
import java.util.UUID;

interface ValidationCustomRepository {

    //TODO validar e adicionar usuari

    List<ValidationEntity> findByAppUserId(UUID app_user);

    void deleteAllValidationByAppUserId(UUID appUserId);
}
