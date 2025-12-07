package dev.local.olympia.trainer_workload_service.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class WorkloadRequest {
    private String username;
    private String firstName;
    private String lastName;
    private Boolean isActive;
    private LocalDate trainingDate;
    private long trainingDuration;
    private String actionType; // "ADD" or "DELETE"
}