package dtemesgen.wellness.tracker.service.impl;

import dtemesgen.wellness.tracker.model.ActionPlan;
import dtemesgen.wellness.tracker.model.User;
import dtemesgen.wellness.tracker.repository.ActionPlanRepository;
import dtemesgen.wellness.tracker.service.ActionPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class ActionPlanServiceImpl implements ActionPlanService {
    private final ActionPlanRepository actionPlanRepo;

    @Override
    public Mono<ServerResponse> getAllActionPlansByUser(ServerRequest request) {
        String userId = request.pathVariable("userId");
        Flux<ActionPlan> actionPlans = actionPlanRepo.findActionPlansByUserId(Long.valueOf(userId)).log();

        return ServerResponse.ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(BodyInserters.fromPublisher(actionPlans, ActionPlan.class));
    }

    @Override
    public Mono<ServerResponse> createActionPlan(ServerRequest request) {
        Mono<ActionPlan> actionPalnMono = request.bodyToMono(ActionPlan.class);

        return actionPalnMono.flatMap(actionPlanRepo::save)
                .flatMap(savedActionPlan -> ServerResponse.ok().bodyValue(savedActionPlan));
    }
}
