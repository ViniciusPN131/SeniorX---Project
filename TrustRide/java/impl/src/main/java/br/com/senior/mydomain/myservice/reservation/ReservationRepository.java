package br.com.senior.mydomain.myservice.reservation;

import br.com.senior.mydomain.myservice.ReservationBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.UUID;

@Repository
interface ReservationRepository extends ReservationBaseRepository, ReservationCustomRepository {

    @Transactional
    @Modifying
    void deleteAllByRouteSchedule_Id(UUID routeId);

}
