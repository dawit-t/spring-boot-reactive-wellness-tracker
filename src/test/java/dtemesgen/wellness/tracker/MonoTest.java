package dtemesgen.wellness.tracker;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class MonoTest {
    @Test
    public void monoTest() {
        Mono<String> monoStr = Mono.just("Computer");
        StepVerifier.create(monoStr)
                .expectNext("Computer")
                .verifyComplete();
    }

    @Test
    public void monoTest_WithError() {
        StepVerifier.create(Mono.error(new RuntimeException("Mono Exception!")).log())
                .expectError(RuntimeException.class)
                .verify();
    }
}
