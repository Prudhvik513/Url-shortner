package com.company.aiengineering.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Standard API response wrapper for all REST endpoints.
 *
 * @param <T> Type of the response payload.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    /**
     * Indicates whether the request was successful.
     */
    private boolean success;

    /**
     * HTTP status code.
     */
    private int status;

    /**
     * Response message.
     */
    private String message;

    /**
     * Response payload.
     */
    private T data;

    /**
     * API request path.
     */
    private String path;

    /**
     * Unique request/trace identifier.
     */
    private String traceId;

    /**
     * Response timestamp.
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    /**
     * Additional response metadata.
     */
    private Map<String, Object> metadata;

    /**
     * Creates a successful response.
     *
     * @param data response payload
     * @param message response message
     * @return ApiResponse
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .status(200)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Creates a successful response with a custom status.
     *
     * @param status HTTP status
     * @param data response payload
     * @param message response message
     * @return ApiResponse
     */
    public static <T> ApiResponse<T> success(
            int status,
            T data,
            String message) {

        return ApiResponse.<T>builder()
                .success(true)
                .status(status)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Creates a failure response.
     *
     * @param status HTTP status
     * @param message error message
     * @return ApiResponse
     */
    public static <T> ApiResponse<T> failure(
            int status,
            String message) {

        return ApiResponse.<T>builder()
                .success(false)
                .status(status)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}