package com.smart.screener.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@Tag(name = "Health", description = "Service health check endpoints")
public class HealthController {

    /**
     * Root endpoint - confirms backend is reachable on Render and other deployments.
     * Avoids the "No static resource ." error when hitting the bare deployment URL.
     */
    @GetMapping("/")
    @Operation(summary = "Root - confirms the AI Resume Analyzer backend is live")
    public ResponseEntity<Map<String, Object>> root() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "message", "AI Resume Analyzer backend is running",
                "api", "/api/screener",
                "health", "/api/health",
                "docs", "/swagger-ui.html"
        ));
    }

    @GetMapping("/api/health")
    @Operation(summary = "Health check - returns service status and timestamp")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "AI Resume Analyzer Backend",
                "version", "1.0.0",
                "timestamp", Instant.now().toString()
        ));
    }
}
