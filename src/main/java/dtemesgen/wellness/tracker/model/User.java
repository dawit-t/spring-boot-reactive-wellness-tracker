package dtemesgen.wellness.tracker.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Data;

@Data
@Table(name = "users")
public class User {
    @Id
    private Long id;
    private String fullName;
}
