package com.mylearningdesk.springai.t01_openai.controller;

import com.mylearningdesk.springai.t01_openai.service.OpenAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/openai")
public class OpenAIController {

    @Autowired
    private OpenAIService openAIService;

    // ChatModel example
    @GetMapping("/response/{prompt}")
    public ResponseEntity<String> getResponse(@PathVariable("prompt") String prompt) {
        if (prompt == null || prompt.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Prompt cannot be empty");
        }
        String response = openAIService.getResponseFromOpenAI(prompt);
        if (response == null || response.isBlank()) {
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //chat-client example
    @GetMapping("/response/chat-client/{prompt}")
    public ResponseEntity<String> getResponseFromChatClient(@PathVariable(name = "prompt", required = true) String prompt) {
        if (prompt == null || prompt.isBlank()) {
            return new ResponseEntity<>("Prompt cannot be empty", HttpStatus.BAD_REQUEST);
        }
        String response = openAIService.getResponseFromChatClient(prompt);
        if (response == null || response.isBlank()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.ok(response);
    }

    // Method to get response with metadata
    @GetMapping("/response/chat-client/metadata/{prompt}")
    public ResponseEntity<String> getResponseWithMetadata(@PathVariable(name = "prompt", required = true) String prompt) {
        if (prompt == null || prompt.isBlank()) {
            return ResponseEntity.badRequest().body("Prompt cannot be empty");
        }
        String response = openAIService.getResponseWithMetadata(prompt);
        if (response == null || response.isBlank()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(response);
    }

    // Recommend users based on the users need.
    // PromptTemplate example
    @PostMapping("/response/chat-client/recommend")
    public ResponseEntity<String> getRecommendationWithPromptTemplate(
            @RequestParam(name = "type", required = false) String type,
            @RequestParam(name = "year", required = false) String year,
            @RequestParam(name = "language", required = false) String language) {
        String response = openAIService.getRecommendation(type, year, language);
        if (response == null || response.isBlank()) {
            return new ResponseEntity<>("No recommendation found", HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
