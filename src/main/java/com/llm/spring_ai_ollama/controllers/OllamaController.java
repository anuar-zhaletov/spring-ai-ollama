package com.llm.spring_ai_ollama.controllers;

import com.llm.spring_ai_ollama.services.OllamaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OllamaController {
    @Autowired
    private OllamaService ollamaService;

    @GetMapping("{question}")
    @ResponseBody
    public String call(@PathVariable String question) {
        return ollamaService.call(question);
    }
}
