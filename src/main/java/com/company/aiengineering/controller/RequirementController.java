package com.company.aiengineering.api;

import com.company.aiengineering.dto.RetrievalRequest;
import com.company.aiengineering.dto.RetrievalResponse;
import com.company.aiengineering.service.RetrievalService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/requirements")
public class RequirementController {

    private final RetrievalService retrievalService;

    public RequirementController(RetrievalService retrievalService) {
        this.retrievalService = retrievalService;
    }

    @PostMapping("/retrieve")
    public RetrievalResponse retrieve(@Valid @RequestBody RetrievalRequest request) {
        return retrievalService.retrieve(request);
    }
}
