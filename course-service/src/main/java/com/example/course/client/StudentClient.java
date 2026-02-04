package com.example.course.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * StudentClient interface for Feign client
 * fallback is used by resilience4j circuit breaker
 */
@FeignClient(name = "student-service", fallback = StudentClientFallback.class)
public interface StudentClient {

    @GetMapping("/student")
    String getAllStudents();
}
