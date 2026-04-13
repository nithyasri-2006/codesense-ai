package com.example;

import java.nio.file.*;
import java.io.IOException;
import java.util.*;

public class IngestService {

    public static List<String> loadCode() throws IOException {
        List<String> documents = new ArrayList<>();

        Path folder = Paths.get("src/main/resources/codebase");

        Files.walk(folder).forEach(path -> {
            if (Files.isRegularFile(path)) {
                try {
                    documents.add(new String(Files.readAllBytes(path)));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        return documents;
    }
}