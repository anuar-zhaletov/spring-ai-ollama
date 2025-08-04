package com.llm.spring_ai_ollama.services;

import com.llm.spring_ai_ollama.tools.DateTimeTools;
import com.llm.spring_ai_ollama.tools.FileSystemTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;

import java.net.URI;
import java.util.List;

@Service
public class OllamaService {
    private final String SESSION_ID = "1";

    @Autowired
    private ChatClient chatClient;

    public String call(String question) {
        return chatClient.prompt()
                .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID, SESSION_ID))
                .tools(new DateTimeTools())//, new FileSystemTools())
                .system("""
                        You should provide response with html tags, css and javascript and it should be interactive beautiful and colorful.
                        Html should be parsable and working.
                        Don't write explanation.
                        """)
//        Take knowledge from context, and if you don't know tell you don't know.
                .user(question)
//                .user(u -> u.text("Display image, and explain what do you see on this picture?")
//                        .media(MimeTypeUtils.IMAGE_PNG, new ClassPathResource("/img.png")))
                .call()
                .content();
    }
}
