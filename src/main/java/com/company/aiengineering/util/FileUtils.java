package com.company.aiengineering.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUtils {
    public static String readAllText(String path) throws IOException {
        return Files.readString(Path.of(path));
    }
}
