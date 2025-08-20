package com.ai.platform.backend.config;

import com.ai.platform.backend.ai.FraudDetectionModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelConfig {

    @Bean
    public FraudDetectionModel fraudDetectionModel() {
        return new FraudDetectionModel();
    }
}