package dev.local.olympia.trainer_workload_service.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "trainers")
public class TrainerWorkload {
    @Id
    private String username;
    private String firstName;
    private String lastName;
    private boolean isActive;
    private List<YearlySummary> years = new ArrayList<>();
}