package br.com.senior.mydomain.myservice.route;

import br.com.senior.mydomain.myservice.RouteBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.UUID;

@Repository
interface RouteRepository extends RouteBaseRepository, RouteCustomRepository {

    @Transactional
    @Modifying
    void deleteAllByRideGroup_Id(UUID rideGroupId);

}
