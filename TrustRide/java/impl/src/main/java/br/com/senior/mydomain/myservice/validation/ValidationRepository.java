package br.com.senior.mydomain.myservice.validation;

import br.com.senior.mydomain.myservice.ValidationBaseRepository;
import br.com.senior.mydomain.myservice.ValidationEntity;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
interface ValidationRepository extends ValidationBaseRepository, ValidationCustomRepository {



}
