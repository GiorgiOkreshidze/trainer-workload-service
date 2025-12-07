package dev.local.olympia.trainer_workload_service.service;

import dev.local.olympia.trainer_workload_service.dto.WorkloadRequest;
import dev.local.olympia.trainer_workload_service.entity.MonthlySummary;
import dev.local.olympia.trainer_workload_service.entity.TrainerWorkload;
import dev.local.olympia.trainer_workload_service.entity.YearlySummary;
import dev.local.olympia.trainer_workload_service.repository.WorkloadRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkloadService {

    private final WorkloadRepository repository;

    public void updateWorkload(WorkloadRequest request) {
        log.info("Updating workload for trainer: {}", request.getUsername());

        // 1. Fetch existing record or create new
        TrainerWorkload workload = repository.findById(request.getUsername())
                .orElse(new TrainerWorkload());

        // 2. Update basic info
        workload.setUsername(request.getUsername());
        workload.setFirstName(request.getFirstName());
        workload.setLastName(request.getLastName());
        workload.setActive(request.getIsActive());

        // 3. Navigate to the correct Year
        int year = request.getTrainingDate().getYear();
        int month = request.getTrainingDate().getMonthValue();

        YearlySummary yearSummary = workload.getYears().stream()
                .filter(y -> y.getYear() == year)
                .findFirst()
                .orElseGet(() -> {
                    YearlySummary newYear = new YearlySummary(year);
                    workload.getYears().add(newYear);
                    return newYear;
                });

        // 4. Navigate to the correct Month
        MonthlySummary monthSummary = yearSummary.getMonths().stream()
                .filter(m -> m.getMonth() == month)
                .findFirst()
                .orElseGet(() -> {
                    MonthlySummary newMonth = new MonthlySummary(month, 0);
                    yearSummary.getMonths().add(newMonth);
                    return newMonth;
                });

        // 5. Calculate Duration
        long currentDuration = monthSummary.getTrainingSummaryDuration();
        if ("ADD".equalsIgnoreCase(request.getActionType())) {
            monthSummary.setTrainingSummaryDuration(currentDuration + request.getTrainingDuration());
        } else if ("DELETE".equalsIgnoreCase(request.getActionType())) {
            long newDuration = currentDuration - request.getTrainingDuration();
            monthSummary.setTrainingSummaryDuration(Math.max(0, newDuration)); // Ensure no negative time
        }

        // 6. Save
        repository.save(workload);
    }

    public TrainerWorkload getWorkload(String username) {
        return repository.findById(username)
                .orElseThrow(() -> new RuntimeException("Trainer not found"));
    }
}
