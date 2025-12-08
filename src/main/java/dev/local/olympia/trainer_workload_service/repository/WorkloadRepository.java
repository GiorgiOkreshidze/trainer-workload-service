package dev.local.olympia.trainer_workload_service.repository;

import dev.local.olympia.trainer_workload_service.entity.TrainerWorkload;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WorkloadRepository extends MongoRepository<TrainerWorkload, String> {
    // Basic CRUD is already provided
    Optional<TrainerWorkload> findByUsername(String username);

}