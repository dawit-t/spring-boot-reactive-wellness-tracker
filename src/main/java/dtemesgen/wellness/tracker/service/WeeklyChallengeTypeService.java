package dtemesgen.wellness.tracker.service;

import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

public interface WeeklyChallengeTypeService {
    Mono<ServerResponse> getAllWeeklyChallengeTypes(ServerRequest request);
    Mono<ServerResponse> getWeeklyChallengeTypeById(ServerRequest request);
    Mono<ServerResponse> createWeeklyChallengeType(ServerRequest request);
}
