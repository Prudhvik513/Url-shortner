package com.company.aiengineering.rag;

import com.company.aiengineering.model.DocumentChunk;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.List;

/**
 * Contract for parsing Markdown documents into logical sections
 * before chunking and indexing.
 */
public interface MarkdownParser {

    /**
     * Parse a markdown file from the file system.
     *
     * @param markdownFile markdown file path
     * @return parsed document sections
     * @throws IOException if the file cannot be read
     */
    List<DocumentChunk> parse(Path markdownFile) throws IOException;

    /**
     * Parse markdown content from an input stream.
     *
     * @param inputStream markdown input stream
     * @param documentName document name
     * @return parsed document sections
     * @throws IOException if the stream cannot be read
     */
    List<DocumentChunk> parse(InputStream inputStream,
                              String documentName) throws IOException;

    /**
     * Parse raw markdown content.
     *
     * @param markdown markdown text
     * @param documentName document name
     * @return parsed document sections
     */
    List<DocumentChunk> parse(String markdown,
                              String documentName);
}