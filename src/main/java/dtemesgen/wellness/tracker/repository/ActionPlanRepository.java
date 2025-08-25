package dtemesgen.wellness.tracker.repository;

import dtemesgen.wellness.tracker.model.ActionPlan;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ActionPlanRepository extends ReactiveCrudRepository<ActionPlan, String> {
    Flux<ActionPlan> findActionPlansByUserId(Long userId);
}