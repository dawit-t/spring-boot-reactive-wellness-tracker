package dtemesgen.wellness.tracker.service.impl;

import dtemesgen.wellness.tracker.model.User;
import dtemesgen.wellness.tracker.repository.UserRepository;
import dtemesgen.wellness.tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepo;

    @Override
    public Mono<ServerResponse> getAllUsers(ServerRequest request) {
        Flux<User> usersFlux = userRepo.findAll().log().delayElements(Duration.ofSeconds(2));

        return ServerResponse.ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(BodyInserters.fromPublisher(usersFlux, User.class));
    }

    @Override
    public Mono<ServerResponse> getUserById(ServerRequest request) {
        String userId = request.pathVariable("id");
        Mono<User> userMono = userRepo.findById(userId);
        return userMono.flatMap(user -> ServerResponse.ok().bodyValue(user))
                .switchIfEmpty(ServerResponse.notFound().build());
    }

    @Override
    public Mono<ServerResponse> createUser(ServerRequest request) {
        Mono<User> userMono = request.bodyToMono(User.class);
        return userMono.flatMap(userRepo::save)
                .flatMap(savedUser -> ServerResponse.ok().bodyValue(savedUser));
    }
}
