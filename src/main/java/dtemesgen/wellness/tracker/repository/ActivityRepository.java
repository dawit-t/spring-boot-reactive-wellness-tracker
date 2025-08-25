package dtemesgen.wellness.tracker.repository;

import dtemesgen.wellness.tracker.model.Activity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface ActivityRepository extends ReactiveCrudRepository<Activity, String> {
    Mono<Activity> findActivitiesByActionPlanId(Long actionPlanId);
}
