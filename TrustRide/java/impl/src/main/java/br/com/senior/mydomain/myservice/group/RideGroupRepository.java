package br.com.senior.mydomain.myservice.group;

import br.com.senior.mydomain.myservice.RideGroupBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
interface RideGroupRepository extends RideGroupBaseRepository, RideGroupCustomRepository {
}
