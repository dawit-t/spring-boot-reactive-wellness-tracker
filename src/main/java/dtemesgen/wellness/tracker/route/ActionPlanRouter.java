package dtemesgen.wellness.tracker.route;

import dtemesgen.wellness.tracker.service.ActionPlanService;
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
public class ActionPlanRouter {
    private final ActionPlanService actionPlanService;

    @Bean
    public RouterFunction<ServerResponse> actionPlansRoutes() {
        return RouterFunctions
                .route(GET("/v1/action-plans/users/{userId}"), actionPlanService::getAllActionPlansByUser)
                .andRoute(POST("/v1/action-plans"), actionPlanService::createActionPlan);
    }
}