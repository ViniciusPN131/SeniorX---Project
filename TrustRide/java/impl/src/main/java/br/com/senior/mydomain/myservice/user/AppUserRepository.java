package br.com.senior.mydomain.myservice.user;

import br.com.senior.mydomain.myservice.AppUserBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
interface AppUserRepository extends AppUserBaseRepository, AppUserCustomRepository {
}
