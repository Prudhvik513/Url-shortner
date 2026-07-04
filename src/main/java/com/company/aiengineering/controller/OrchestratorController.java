package com.company.aiengineering.controller;

import com.company.aiengineering.model.orchestrator.OrchestratorRequest;
import com.company.aiengineering.model.orchestrator.OrchestratorResponse;
import com.company.aiengineering.orchestrator.OrchestratorAgent;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller exposing the AI Engineering Orchestrator.
 *
 * This is the single entry point for executing the
 * complete AI Engineering workflow.
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orchestrator")
public class OrchestratorController {

    private final OrchestratorAgent orchestratorAgent;

    /**
     * Execute complete AI Engineering workflow.
     *
     * @param request orchestrator request
     * @return workflow response
     */
    @PostMapping("/execute")
    public ResponseEntity<OrchestratorResponse> execute(
            @Valid @RequestBody OrchestratorRequest request) {

        log.info("Received orchestration request for project={}",
                request.getProjectName());

        OrchestratorResponse response =
                orchestratorAgent.execute(request);

        return ResponseEntity.ok(response);
    }

    /**
     * Execute workflow in a specific mode.
     *
     * Example:
     * FULL
     * REQUIREMENT_ONLY
     * ARCHITECTURE_ONLY
     * CODE_ONLY
     */
    @PostMapping("/execute/{mode}")
    public ResponseEntity<OrchestratorResponse> execute(
            @PathVariable String mode,
            @Valid @RequestBody OrchestratorRequest request) {

        request.setExecutionMode(mode);

        log.info("Executing workflow in {} mode.", mode);

        return ResponseEntity.ok(
                orchestratorAgent.execute(request));
    }

    /**
     * Health endpoint.
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("AI Engineering Orchestrator is running.");
    }

    /**
     * Version endpoint.
     */
    @GetMapping("/version")
    public ResponseEntity<String> version() {
        return ResponseEntity.ok("AI Engineering Platform v1.0");
    }
}