package dtemesgen.wellness.tracker.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;

@Data
@Table(name = "action_plans")
public class ActionPlan {
    @Id
    private Long id;
    private Long userId;
    private Long weeklyChallengeTypeId;
    private int targetRating;
    private String memo;
}