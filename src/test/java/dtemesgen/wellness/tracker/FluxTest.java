package dtemesgen.wellness.tracker;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

public class FluxTest {
    @Test
    public void fluxTest() {

        
        Flux<String> strFlux = Flux
                .just("Computer", "Laptop", "MacbookPro")
                //.concatWith(Flux.error(new RuntimeException("Flux Test Exception!")))
                .concatWith(Flux.just("Post exception stream"))
                .log();

        strFlux.subscribe(System.out::println,
                System.err::println,
                () -> System.out.println("Completed!"));
    }

    @Test
    public void fluxTestElements_WithoutErrors() {
        Flux<String> strFlux = Flux
                .just("Computer", "Laptop", "MacbookPro")
                .log();

        StepVerifier.create(strFlux)
                .expectNext("Computer")
                .expectNext("Laptop")
                .expectNext("MacbookPro")
                .verifyComplete();
    }

    @Test
    public void fluxTestElements_WithErrors() {
        Flux<String> strFlux = Flux
                .just("Computer", "Laptop", "MacbookPro")
                .concatWith(Flux.error(new RuntimeException("Flux Test Exception!")))
                .log();

        StepVerifier.create(strFlux)
                .expectNext("Computer")
                .expectNext("Laptop")
                .expectNext("MacbookPro")
                .expectError(RuntimeException.class)
                //.expectErrorMessage("Flux Test Exception!")
                .verify();
    }

    @Test
    public void fluxTestElements_Count_WithErrors() {
        Flux<String> strFlux = Flux
                .just("Element1", "Element2", "Element3", "Element4")
                .concatWith(Flux.error(new RuntimeException("Flux Test Exception!")))
                .log();

        StepVerifier.create(strFlux)
                .expectNextCount(4)
                .expectError(RuntimeException.class)
                //.expectErrorMessage("Flux Test Exception!")
                .verify();
    }
}
