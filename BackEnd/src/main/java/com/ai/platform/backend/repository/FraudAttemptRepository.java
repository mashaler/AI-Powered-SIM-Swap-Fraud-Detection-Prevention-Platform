package com.ai.platform.backend.repository;

import com.ai.platform.backend.model.FraudAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FraudAttemptRepository extends JpaRepository<FraudAttempt, Long> {
    List<FraudAttempt> findAllByOrderByDetectedAtDesc();
}
