package com.mylearningdesk.springai.t02_ollama.controller;

import com.mylearningdesk.springai.t02_ollama.service.OllamaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ollama")
public class OllamaController {
    Logger logger = LoggerFactory.getLogger(OllamaController.class);

    @Autowired
    private OllamaService ollamaService;

    @RequestMapping(method = RequestMethod.GET, value = "/response")
    public ResponseEntity<String> getOllamaResponse(@RequestParam("prompt") String prompt) {
        if (prompt == null || prompt.isBlank()) {
            return ResponseEntity.badRequest().body("Prompt cannot be null or empty");
        }
        try {
            String response = ollamaService.getResponseWithMetadata(prompt);
            if (response == null || response.isBlank()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error while getting response from Ollama", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to generate response from Ollama");
        }
    }
}
