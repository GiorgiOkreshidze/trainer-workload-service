package dev.local.olympia.trainer_workload_service.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor // <--- Important for Spring Data
public class YearlySummary {
    private int year;
    private List<MonthlySummary> months = new ArrayList<>();

    public YearlySummary(int year) {
        this.year = year;
    }
}
