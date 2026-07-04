package com.company.aiengineering.model.agent.code;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * Represents generation metrics and execution statistics produced
 * by the Code Generation Agent.
 *
 * This information is useful for reporting, auditing, monitoring,
 * and validating the generated project.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GenerationStatistics {

    /**
     * Total number of generated files.
     */
    private Integer totalFiles;

    /**
     * Number of production source files.
     */
    private Integer sourceFiles;

    /**
     * Number of test files.
     */
    private Integer testFiles;

    /**
     * Number of configuration files.
     */
    private Integer configurationFiles;

    /**
     * Number of build files.
     */
    private Integer buildFiles;

    /**
     * Number of SQL migration files.
     */
    private Integer sqlFiles;

    /**
     * Number of documentation files.
     */
    private Integer documentationFiles;

    /**
     * Number of resource files.
     */
    private Integer resourceFiles;

    /**
     * Total estimated lines of generated code.
     */
    private Integer totalLinesOfCode;

    /**
     * Estimated production lines of code.
     */
    private Integer productionLinesOfCode;

    /**
     * Estimated test lines of code.
     */
    private Integer testLinesOfCode;

    /**
     * Number of generated Java classes.
     */
    private Integer javaClasses;

    /**
     * Number of REST controllers.
     */
    private Integer controllers;

    /**
     * Number of service classes.
     */
    private Integer services;

    /**
     * Number of repository interfaces.
     */
    private Integer repositories;

    /**
     * Number of entity classes.
     */
    private Integer entities;

    /**
     * Number of DTO classes.
     */
    private Integer dtos;

    /**
     * Number of mapper classes.
     */
    private Integer mappers;

    /**
     * Number of exception handling classes.
     */
    private Integer exceptionClasses;

    /**
     * Number of generated API endpoints.
     */
    private Integer apiEndpoints;

    /**
     * Number of generated database tables/entities.
     */
    private Integer databaseObjects;

    /**
     * Number of generated unit test cases.
     */
    private Integer unitTests;

    /**
     * Number of generated integration test cases.
     */
    private Integer integrationTests;

    /**
     * Number of generated test scenarios.
     */
    private Integer testScenarios;

    /**
     * Estimated code coverage percentage.
     */
    private Double estimatedCodeCoverage;

    /**
     * Indicates whether the generated project is build-ready.
     */
    @Builder.Default
    private Boolean buildReady = true;

    /**
     * Indicates whether the generated project is deployment-ready.
     */
    @Builder.Default
    private Boolean deploymentReady = false;

    /**
     * Estimated implementation complexity.
     * LOW | MEDIUM | HIGH
     */
    private String complexity;

    /**
     * Estimated implementation effort.
     * SMALL | MEDIUM | LARGE
     */
    private String estimatedEffort;

    /**
     * Estimated generation time in milliseconds.
     */
    private Long generationTimeMs;

    /**
     * Overall confidence score for the generated project.
     * Range: 0.0 - 1.0
     */
    private Double confidenceScore;

    /**
     * Warnings generated during code generation.
     */
    private List<String> warnings;

    /**
     * Recommendations for improving the generated project.
     */
    private List<String> recommendations;

    /**
     * Additional execution metadata.
     */
    private Map<String, Object> metadata;
}