package com.example.course.client;

import org.springframework.stereotype.Component;

/**
 * Fallback implementation for StudentClient
 * used by resilience4j circuit breaker
 */
@Component
public class StudentClientFallback implements StudentClient {

    @Override
    public String getAllStudents() {
        return "";
    }
}
