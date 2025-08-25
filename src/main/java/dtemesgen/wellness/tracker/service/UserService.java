package dtemesgen.wellness.tracker.service;

import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

public interface UserService {
    Mono<ServerResponse> getAllUsers(ServerRequest request);
    Mono<ServerResponse> getUserById(ServerRequest request);
    Mono<ServerResponse> createUser(ServerRequest request);
}
