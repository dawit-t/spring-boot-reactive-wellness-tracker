package dtemesgen.wellness.tracker.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;

@Data
@Table(name = "weekly_challenge_types")
public class WeeklyChallengeType {
    @Id
    private Long id;
    private String name;
    private String description;
}