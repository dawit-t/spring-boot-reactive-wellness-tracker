package dtemesgen.wellness.tracker.route;

import dtemesgen.wellness.tracker.service.ActivityService;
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
public class ActivityRouter {
    private final ActivityService activityService;

    @Bean
    public RouterFunction<ServerResponse> activityRoutes() {
        return RouterFunctions
                .route(GET("/v1/activities/users/{userId}"), activityService::getAllActivitiesByUser)
                .andRoute(GET("/v1/activities/{id}"), activityService::getActivityById)
                .andRoute(POST("/v1/activities"), activityService::createActivity);
    }
}
