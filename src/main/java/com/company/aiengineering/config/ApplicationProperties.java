package com.company.aiengineering.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "app")
public class ApplicationProperties {

    private Rag rag = new Rag();

    private Retrieval retrieval = new Retrieval();

    private Ingestion ingestion = new Ingestion();

    @Data
    public static class Rag {
        private String collectionName;
        private Integer defaultTopK;
    }

    @Data
    public static class Retrieval {
        private boolean enableHybridSearch;
        private boolean rerankResults;
    }

    @Data
    public static class Ingestion {
        private boolean autoIndexOnStartup;
    }
}