package dtemesgen.wellness.tracker.service;

import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

public interface ActionPlanService {
    Mono<ServerResponse> getAllActionPlansByUser(ServerRequest request);
    Mono<ServerResponse> createActionPlan(ServerRequest request);
}