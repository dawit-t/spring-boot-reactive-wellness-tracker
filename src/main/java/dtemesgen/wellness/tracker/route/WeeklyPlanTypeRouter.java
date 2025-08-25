package dtemesgen.wellness.tracker.route;

import dtemesgen.wellness.tracker.service.WeeklyChallengeTypeService;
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
public class WeeklyPlanTypeRouter {
    private final WeeklyChallengeTypeService weeklyChallengeTypesService;

    @Bean
    public RouterFunction<ServerResponse> weeklyPlanTypeRoutes() {
        return RouterFunctions
                .route(GET("/v1/weekly-plans"), weeklyChallengeTypesService::getAllWeeklyChallengeTypes)
                .andRoute(GET("/v1/weekly-plans/{id}"), weeklyChallengeTypesService::getWeeklyChallengeTypeById)
                .andRoute(POST("/v1/weekly-plans"), weeklyChallengeTypesService::createWeeklyChallengeType);
    }
}
