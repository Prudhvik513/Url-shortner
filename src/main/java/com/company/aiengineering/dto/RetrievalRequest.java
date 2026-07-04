package com.company.aiengineering.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RetrievalRequest {

    @NotBlank(message = "Query cannot be blank.")
    private String query;

    @Builder.Default
    @Min(1)
    @Max(20)
    private Integer topK = 5;

    @Builder.Default
    private Boolean hybridSearch = true;

    @Builder.Default
    private Boolean includeContent = true;
}