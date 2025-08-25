package dtemesgen.wellness.tracker;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.reactive.server.WebTestClient;
//import org.springframework.security.test.context.support.WithMockUser;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import dtemesgen.wellness.tracker.model.User;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureWebTestClient
public class UserRouterTest {

    @Autowired
    WebTestClient client;

    @Test
    //@WithMockUser(username = "dawit", password = "dawit")
    public void getAllUsersTest() {
        Flux<User> usersStream = client.get()
                .uri("/v1/users")
                .accept(MediaType.TEXT_EVENT_STREAM)
                .exchange()
                .expectStatus().isOk()
                .returnResult(User.class)
                .getResponseBody();

        StepVerifier.create(usersStream)
                .expectSubscription()
                .expectNext(new User())
                .verifyComplete();
    }
}
