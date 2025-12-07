package dev.local.olympia.trainer_workload_service.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor // <--- Important for Spring Data
public class MonthlySummary {
    private int month;
    private long trainingSummaryDuration;

    public MonthlySummary(int month, long duration) {
        this.month = month;
        this.trainingSummaryDuration = duration;
    }
}
