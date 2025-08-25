package dtemesgen.wellness.tracker.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;

@Data
@Table(name = "activities")
public class Activity {
    @Id
    private Long id;
    private Long actionPlanId;
    private long datetime;
    private int rating;
    private String memo;
}