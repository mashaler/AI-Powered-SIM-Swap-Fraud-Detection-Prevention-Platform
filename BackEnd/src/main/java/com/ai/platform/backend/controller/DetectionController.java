package com.ai.platform.backend.controller;

import com.ai.platform.backend.dto.DetectionRequest;
import com.ai.platform.backend.dto.DetectionResponse;
import com.ai.platform.backend.service.FraudDetectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/detection")
public class DetectionController {

    @Autowired
    private FraudDetectionService fraudDetectionService;

    @PostMapping
    public ResponseEntity<DetectionResponse> analyzeTransaction(
            @Valid @RequestBody DetectionRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        DetectionResponse response = fraudDetectionService.analyzeTransaction(request, userDetails.getUsername());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/history")
    public ResponseEntity<List<DetectionResponse>> getDetectionHistory(
            @AuthenticationPrincipal UserDetails userDetails) {
        List<DetectionResponse> history = fraudDetectionService.getDetectionHistory(userDetails.getUsername());
        return ResponseEntity.ok(history);
    }
}