package dev.local.olympia.trainer_workload_service.messaging;

import dev.local.olympia.trainer_workload_service.dto.WorkloadRequest;
import dev.local.olympia.trainer_workload_service.service.WorkloadService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class WorkloadListener {

    private final WorkloadService workloadService;

    @JmsListener(destination = "trainer.workload.queue")
    public void receiveWorkloadUpdate(WorkloadRequest request) {
        log.info("Received workload update for: {}", request.getUsername());

        if (request.getTrainingDuration() <= 0) {
            // This throws an exception to trigger DLQ (See Step 6)
            throw new IllegalArgumentException("Invalid duration");
        }

        // Call your internal business logic
        workloadService.updateWorkload(
                request
        );
    }
}