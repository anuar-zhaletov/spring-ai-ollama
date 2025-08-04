package com.llm.spring_ai_ollama.tools;

import org.springframework.ai.tool.annotation.Tool;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class FileSystemTools {
    private final String FOLDER = "PLACE_HERE_FOLDER_PATH";

    @Tool(description = "List of files")
    public List<String> getListOfFiles() throws Exception{
        System.out.println("Called getListOfFiles");
        try (var stream = Files.walk(Paths.get(FOLDER))) {
            return stream
                    .filter(Files::isRegularFile)
                    .map(Path::toString)
                    .collect(Collectors.toList());
        }
    }
}
