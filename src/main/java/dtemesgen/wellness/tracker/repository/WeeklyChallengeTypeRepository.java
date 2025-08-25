package dtemesgen.wellness.tracker.repository;

import dtemesgen.wellness.tracker.model.WeeklyChallengeType;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeeklyChallengeTypeRepository extends ReactiveCrudRepository<WeeklyChallengeType, String> {
}
