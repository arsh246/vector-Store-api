package com.vectorstoreapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmbeddingService {

    @Value("${openai.api.key}")
    private String openaiApiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Double> embedText(String inputText) {
        try {
            String url = "https://api.openai.com/v1/embeddings";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(openaiApiKey);

            Map<String, Object> req = new HashMap<>();
            req.put("input", inputText);
            req.put("model", "text-embedding-3-small");

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(req, headers);

            ResponseEntity<EmbeddingResponse> response = restTemplate.postForEntity(url, entity, EmbeddingResponse.class);

            return response.getBody().getData().get(0).getEmbeddings();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch embeddings", e);
        }
    }
}
