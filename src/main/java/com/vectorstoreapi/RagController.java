package com.vectorstoreapi;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    @Autowired
    private VectorSearchService vectorSearchService;

    @PostMapping("/ask")
    public ResponseEntity<String> askRag(@RequestBody Map<String,String> map){
        if(!map.containsKey("question")){
            return ResponseEntity.badRequest().body("question is required");
        }
        String question = map.get("question");
        String answer = vectorSearchService.generateAnswer(question);
        return ResponseEntity.ok(answer);
    }
}
