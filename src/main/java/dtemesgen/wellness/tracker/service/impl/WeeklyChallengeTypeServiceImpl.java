package dtemesgen.wellness.tracker.service.impl;

import dtemesgen.wellness.tracker.model.User;
import dtemesgen.wellness.tracker.model.WeeklyChallengeType;
import dtemesgen.wellness.tracker.repository.WeeklyChallengeTypeRepository;
import dtemesgen.wellness.tracker.service.WeeklyChallengeTypeService;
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
public class WeeklyChallengeTypeServiceImpl implements WeeklyChallengeTypeService {
    private final WeeklyChallengeTypeRepository weeklyChallengeRepo;

    @Override
    public Mono<ServerResponse> getAllWeeklyChallengeTypes(ServerRequest request) {
        Flux<WeeklyChallengeType> weeklyChallenges = weeklyChallengeRepo.findAll().log().delayElements(Duration.ofSeconds(2));

        return ServerResponse.ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(BodyInserters.fromPublisher(weeklyChallenges, WeeklyChallengeType.class));
    }

    @Override
    public Mono<ServerResponse> getWeeklyChallengeTypeById(ServerRequest request) {
        String weeklyChallengeTypeId = request.pathVariable("id");
        Mono<WeeklyChallengeType> weeklyChallengeMono = weeklyChallengeRepo.findById(weeklyChallengeTypeId);
        return weeklyChallengeMono.flatMap(challengeType -> ServerResponse.ok().bodyValue(challengeType))
                .switchIfEmpty(ServerResponse.notFound().build());
    }

    @Override
    public Mono<ServerResponse> createWeeklyChallengeType(ServerRequest request) {
        Mono<WeeklyChallengeType> weeklyChallengesMono = request.bodyToMono(WeeklyChallengeType.class);
        return weeklyChallengesMono.flatMap(weeklyChallengeRepo::save)
                .flatMap(savedWeeklyChallengeType -> ServerResponse.ok().bodyValue(savedWeeklyChallengeType));
    }
}
