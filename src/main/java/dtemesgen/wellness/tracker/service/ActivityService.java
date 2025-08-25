package dtemesgen.wellness.tracker.service;

import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

public interface ActivityService {
    Mono<ServerResponse> getAllActivitiesByUser(ServerRequest request);
    Mono<ServerResponse> getActivityById(ServerRequest request);
    Mono<ServerResponse> createActivity(ServerRequest request);
}
