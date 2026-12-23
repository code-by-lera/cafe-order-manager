package service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileExporter {
    private static final String FOLDER = "exports";
    private static final DateTimeFormatter FILE_TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyy_MM_dd");

    public String write(String type, String content) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("File type cannot be null or blank!");
        }
        if (content == null) {
            throw new IllegalArgumentException("Content cannot be null!");
        }

        File dir = new File(FOLDER);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String path = FOLDER + "/" + buildFileName(type.trim());

        try (FileWriter writer = new FileWriter(path)) {
            writer.write(content);
            return path;
        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
            return null;
        }
    }

    private String buildFileName(String type) {
        String timestamp = LocalDateTime.now().format(FILE_TIMESTAMP);
        return type + "_" + timestamp + ".txt";
    }
}