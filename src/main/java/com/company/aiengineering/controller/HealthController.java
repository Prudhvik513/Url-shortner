package com.company.aiengineering.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.info.BuildProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Health and application information endpoints.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

    private final BuildProperties buildProperties;

    @Value("${spring.application.name:AI Engineering Platform}")
    private String applicationName;

    public HealthController(BuildProperties buildProperties) {
        this.buildProperties = buildProperties;
    }

    /**
     * Basic health check.
     *
     * GET /api/v1/health
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> health() {

        log.debug("Health check requested.");

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "UP");
        response.put("application", applicationName);
        response.put("timestamp", LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    /**
     * Readiness endpoint.
     *
     * GET /api/v1/health/ready
     */
    @GetMapping("/ready")
    public ResponseEntity<Map<String, Object>> readiness() {

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "READY");
        response.put("timestamp", LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    /**
     * Liveness endpoint.
     *
     * GET /api/v1/health/live
     */
    @GetMapping("/live")
    public ResponseEntity<Map<String, Object>> liveness() {

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "ALIVE");
        response.put("timestamp", LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    /**
     * Application information.
     *
     * GET /api/v1/health/info
     */
    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> info() {

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("application", applicationName);

        if (buildProperties != null) {
            response.put("name", buildProperties.getName());
            response.put("version", buildProperties.getVersion());
            response.put("artifact", buildProperties.getArtifact());
            response.put("group", buildProperties.getGroup());
            response.put("buildTime", buildProperties.getTime());
        }

        response.put("timestamp", LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    /**
     * Ping endpoint.
     *
     * GET /api/v1/health/ping
     */
    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("pong");
    }
}