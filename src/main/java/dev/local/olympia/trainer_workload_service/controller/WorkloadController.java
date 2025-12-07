package dev.local.olympia.trainer_workload_service.controller;

import dev.local.olympia.trainer_workload_service.dto.WorkloadRequest;
import dev.local.olympia.trainer_workload_service.entity.TrainerWorkload;
import dev.local.olympia.trainer_workload_service.service.WorkloadService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workload")
@RequiredArgsConstructor
@Slf4j
public class WorkloadController {

    private final WorkloadService service;

    @PostMapping
    public ResponseEntity<Void> updateWorkload(
            @RequestBody WorkloadRequest request,
            @RequestHeader(value = "X-Transaction-Id", required = false) String transactionId) {

        // Put Transaction ID into MDC for logging
        if (transactionId != null) {
            MDC.put("transactionId", transactionId);
        }

        log.info("Received request to {} training for trainer: {}", request.getActionType(), request.getUsername());

        service.updateWorkload(request);

        // Clear MDC after processing to prevent memory leaks/pollution
        MDC.clear();

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{username}")
    public ResponseEntity<TrainerWorkload> getTrainerWorkload(@PathVariable String username) {
        return ResponseEntity.ok(service.getWorkload(username));
    }
}
