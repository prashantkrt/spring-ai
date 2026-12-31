package com.mylearningdesk.springai.t05_rag.controller;


import com.mylearningdesk.springai.t05_rag.service.RequestService;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rag")
public class ProductControllerRag {

    @Autowired
    private RequestService requestService;

    @PostMapping("/ask")
    public ResponseEntity<String> askQuestionUsingRag(@RequestParam String query) {
        String answer = requestService.askQuestion(query);
        return ResponseEntity.ok(answer);
    }
}
