package dtemesgen.wellness.tracker.route;

import dtemesgen.wellness.tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;

@RequiredArgsConstructor
@Configuration
public class UserRouter {
    private final UserService usersService;

    @Bean
    public RouterFunction<ServerResponse> userRoutes() {
        return RouterFunctions
                .route(GET("/v1/users"), usersService::getAllUsers)
                .andRoute(GET("/v1/users/{id}"), usersService::getUserById)
                .andRoute(POST("/v1/users"), usersService::createUser);
    }
}

