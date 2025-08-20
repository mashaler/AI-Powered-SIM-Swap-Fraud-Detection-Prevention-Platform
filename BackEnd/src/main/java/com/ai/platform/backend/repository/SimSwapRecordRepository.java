package com.ai.platform.backend.repository;

import com.ai.platform.backend.model.SimSwapRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SimSwapRecordRepository extends JpaRepository<SimSwapRecord, Long> {
    List<SimSwapRecord> findByPhoneNumberOrderBySwapDateDesc(String phoneNumber);
}
