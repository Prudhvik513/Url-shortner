package com.company.aiengineering.service.impl;

import com.company.aiengineering.model.DocumentChunk;
import com.company.aiengineering.rag.MarkdownParser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Parses Markdown documents into logical sections based on headings.
 */
@Slf4j
@Service
public class MarkdownParserServiceImpl implements MarkdownParser {

    /**
     * Parse a markdown file into DocumentChunk objects.
     *
     * @param markdownFile markdown file path
     * @return parsed sections
     * @throws IOException if file cannot be read
     */
    @Override
    public List<DocumentChunk> parse(Path markdownFile) throws IOException {

        log.info("Parsing markdown file : {}", markdownFile);

        List<String> lines = Files.readAllLines(markdownFile, StandardCharsets.UTF_8);

        List<DocumentChunk> chunks = new ArrayList<>();

        StringBuilder content = new StringBuilder();

        String currentHeading = "Introduction";

        int sequence = 1;

        for (String line : lines) {

            // New markdown heading
            if (line.matches("^#{1,6}\\s+.*")) {

                // Save previous section
                if (!content.isEmpty()) {

                    chunks.add(buildChunk(
                            markdownFile,
                            currentHeading,
                            content.toString().trim(),
                            sequence++
                    ));

                    content.setLength(0);
                }

                currentHeading = line.replaceFirst("^#{1,6}\\s*", "").trim();
            } else {
                content.append(line).append(System.lineSeparator());
            }
        }

        // Last section
        if (!content.isEmpty()) {
            chunks.add(buildChunk(
                    markdownFile,
                    currentHeading,
                    content.toString().trim(),
                    sequence
            ));
        }

        log.info("Parsed {} markdown sections.", chunks.size());

        return chunks;
    }

    @Override
    public List<DocumentChunk> parse(InputStream inputStream,
                                     String documentName) throws IOException {

        String markdown = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        return parse(markdown, documentName);
    }

    @Override
    public List<DocumentChunk> parse(String markdown,
                                     String documentName) {

        if (markdown == null || markdown.isBlank()) {
            return List.of();
        }

        List<String> lines = List.of(markdown.split("\r?\n"));
        List<DocumentChunk> chunks = new ArrayList<>();

        StringBuilder content = new StringBuilder();
        String currentHeading = "Introduction";
        int sequence = 1;

        for (String line : lines) {
            if (line.matches("^#{1,6}\\s+.*")) {
                if (!content.isEmpty()) {
                    chunks.add(buildChunk(
                            documentName,
                            currentHeading,
                            content.toString().trim(),
                            sequence++
                    ));
                    content.setLength(0);
                }
                currentHeading = line.replaceFirst("^#{1,6}\\s*", "").trim();
            } else {
                content.append(line).append(System.lineSeparator());
            }
        }

        if (!content.isEmpty()) {
            chunks.add(buildChunk(
                    documentName,
                    currentHeading,
                    content.toString().trim(),
                    sequence
            ));
        }

        return chunks;
    }

    /**
     * Build DocumentChunk object.
     */
    private DocumentChunk buildChunk(String documentName,
                                     String heading,
                                     String content,
                                     int sequence) {

        return DocumentChunk.builder()
                .id(documentName + "-" + sequence)
                .documentName(documentName)
                .heading(heading)
                .content(content)
                .sequence(sequence)
                .build();
    }
    private DocumentChunk buildChunk(Path file,
                                     String heading,
                                     String content,
                                     int sequence) {

        return DocumentChunk.builder()
                .id(file.getFileName() + "-" + sequence)
                .documentName(file.getFileName().toString())
                .heading(heading)
                .content(content)
                .sequence(sequence)
                .build();
    }

}