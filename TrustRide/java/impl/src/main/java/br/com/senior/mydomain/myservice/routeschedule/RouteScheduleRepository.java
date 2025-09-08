package br.com.senior.mydomain.myservice.routeschedule;

import br.com.senior.mydomain.myservice.RouteScheduleBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.UUID;

@Repository
interface RouteScheduleRepository extends RouteScheduleBaseRepository, RouteScheduleCustomRepository {

    @Transactional
    @Modifying
    void deleteAllByRoute_Id(UUID routeId);

}
