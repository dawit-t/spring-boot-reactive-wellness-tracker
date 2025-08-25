package dtemesgen.wellness.tracker.service.impl;

import dtemesgen.wellness.tracker.model.Activity;
import dtemesgen.wellness.tracker.repository.ActivityRepository;
import dtemesgen.wellness.tracker.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ActivityImpl implements ActivityService {
    private final ActivityRepository activityRepo;

    @Override
    public Mono<ServerResponse> getAllActivitiesByUser(ServerRequest request) {
        String userId = request.pathVariable("userId");
        Mono<Activity> activitiesMono = activityRepo.findActivitiesByActionPlanId(Long.valueOf(userId));

        return activitiesMono.flatMap(actionPlan -> ServerResponse.ok().bodyValue(actionPlan))
                .switchIfEmpty(ServerResponse.notFound().build());
    }

    @Override
    public Mono<ServerResponse> getActivityById(ServerRequest request) {
        String activityId = request.pathVariable("id");
        Mono<Activity> activityMono = activityRepo.findById(activityId);

        return activityMono.flatMap(activity -> ServerResponse.ok().bodyValue(activity))
                .switchIfEmpty(ServerResponse.notFound().build());
    }

    @Override
    public Mono<ServerResponse> createActivity(ServerRequest request) {
        Mono<Activity> activityMono = request.bodyToMono(Activity.class);

        return activityMono.flatMap(activityRepo::save)
                .flatMap(savedActivity -> ServerResponse.ok().bodyValue(savedActivity));
    }
}
