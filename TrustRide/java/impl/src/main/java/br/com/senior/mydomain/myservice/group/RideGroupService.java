package br.com.senior.mydomain.myservice.group;

import br.com.senior.messaging.ErrorCategory;
import br.com.senior.messaging.model.ServiceException;
import br.com.senior.mydomain.myservice.RideGroup;
import br.com.senior.mydomain.myservice.RideGroupEntity;
import br.com.senior.platform.translationhub.api.TranslationHubApi;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

@Service
public class RideGroupService {

    @Inject
    private TranslationHubApi translationHubApi;

    @Inject
    private RideGroupRepository rideGroupRepository;

    public RideGroupEntity findRideGroupByRouteScheduleId(UUID routeScheduleId) {
        List<RideGroupEntity> rideGroupEntities = rideGroupRepository.findGroupByRouteScheduleId(routeScheduleId);
        if (rideGroupEntities.size() > 1)
            throw new ServiceException(ErrorCategory.CONFLICT, translationHubApi.getMessage("br.com.senior.my_domain.my_service.route_in_more_then_one_group"));
        return rideGroupEntities.get(0);
    }

    public void deleteCascadeById(UUID rideGroupId) {
        rideGroupRepository.deleteCascadeById(rideGroupId);
    }

    public List<RideGroupEntity> findRideGroupByAppUserId(UUID appUserId) {
        return rideGroupRepository.findRideGroupByAppUserId(appUserId);
    }

    public void deleteById(UUID rideGroupId) {
        rideGroupRepository.deleteById(rideGroupId);
    }

    public RideGroup updateRideGroupName(String rideGroupId, String newName) {
        UUID id;
        try {
            id = UUID.fromString(rideGroupId);
            rideGroupRepository.updateRideGroupName(id, newName);
            RideGroupEntity entity = rideGroupRepository.findById(id)
                    .orElseThrow(() -> new ServiceException(ErrorCategory.OBJECT_NOT_FOUND, translationHubApi.getMessage("br.com.senior.my_domain.my_service.ride_group_not_exists")));
            return new RideGroup(entity.getId().toString(), entity.getName(), null, null, null, null, null);
        } catch (Exception e) {
            throw new ServiceException(ErrorCategory.BAD_REQUEST, e);
        }
    }
}
