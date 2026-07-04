package com.company.aiengineering.service.prompt;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class PromptLoader {

    public String loadPrompt(String resourcePath) {
        try {
            var resource = new ClassPathResource(resourcePath);

            if (!resource.exists()) {
                throw new IllegalArgumentException(
                        "Prompt not found: " + resourcePath);
            }

            return new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8)
                    .trim();

        } catch (IOException ex) {
            throw new IllegalStateException("Unable to load prompt: " + resourcePath, ex);
        }
    }
}
