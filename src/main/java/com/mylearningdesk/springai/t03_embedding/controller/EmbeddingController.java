package com.mylearningdesk.springai.t03_embedding.controller;

import com.mylearningdesk.springai.t03_embedding.service.EmbeddingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/embeddings")
public class EmbeddingController {

    @Autowired
    private EmbeddingService embeddingService;

    // req url :http://localhost:8080/api/embeddings/getEmbeddings/How are you?
    @PostMapping("/getEmbeddings/{input}")
    public ResponseEntity<float[]> getEmbeddings(@PathVariable String input) {
        return new ResponseEntity<>(embeddingService.getEmbeddings(input), HttpStatus.OK);
    }

    // req url :http://localhost:8080/api/embeddings/getEmbeddingsWithParams?input=How are you?, I love Java programming, What is Spring Boot?&model=text-embedding-3-small&dimensions=2
    @PostMapping("/getEmbeddingsWithParams")
    public ResponseEntity<float[]> getEmbeddingsWithParams(@RequestParam String input, @RequestParam String model, @RequestParam Integer dimensions) {
        return new ResponseEntity<>(embeddingService.getEmbeddings(input, model, dimensions), HttpStatus.OK);
    }

    // For similarity check
    // URL: http://localhost:8080/api/embeddings/similarityCheck?input1=How are you?&input2=I love Java programming
    @PostMapping("/similarityCheck")
    public ResponseEntity<Double> similarityCheck(@RequestParam String input1, @RequestParam String input2) {
        float[] embedding1 = embeddingService.getEmbeddings(input1);
        float[] embedding2 = embeddingService.getEmbeddings(input2);
        double similarity = embeddingService.calculateSimilarity(embedding1, embedding2);
        return new ResponseEntity<>(similarity, HttpStatus.OK);
    }
}
