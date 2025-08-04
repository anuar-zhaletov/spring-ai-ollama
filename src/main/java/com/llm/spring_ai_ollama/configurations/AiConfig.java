package com.llm.spring_ai_ollama.configurations;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Configuration
public class AiConfig {
    private final String FOLDER = "PLACE_HERE_FOLDER_PATH";

    @Bean
    public ChatClient chatClient(OllamaChatModel ollamaChatModel, ChatMemory chatMemory, VectorStore vectorStore) {
        return ChatClient.builder(ollamaChatModel)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build(),
                        QuestionAnswerAdvisor.builder(vectorStore).build())
                .build();
    }

    @Bean
    public VectorStore vectorStore(EmbeddingModel embeddingModel) throws IOException {
        SimpleVectorStore vectorStore = SimpleVectorStore.builder(embeddingModel).build();
        List<Document> documents = new ArrayList<>();
        Files.walk(Path.of(FOLDER))
                .filter(Files::isRegularFile)
                .filter(path -> !path.endsWith("Credentials"))
                .forEach(path -> {
                    try {
                        String content = Files.readString(path);
                        Document doc = new Document(content, Map.of("fileName", path.toString()));
                        documents.add(doc);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
        vectorStore.add(documents);
        return vectorStore;
    }
}
