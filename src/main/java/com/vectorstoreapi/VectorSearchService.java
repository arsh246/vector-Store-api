package com.vectorstoreapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VectorSearchService {

    @Autowired
    private EmbeddingService embeddingService;

    @Autowired
    private VectorRepository vectorRepository;

    public String generateAnswer(String userQuery){
        List<Double> queryEmbedding = embeddingService.embedText(userQuery);

        String vectorStr = "(" + queryEmbedding.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ")) + ")";

        List<VectorDocument> topDocs = vectorRepository.searchSimilar(vectorStr,3);

        StringBuilder context = new StringBuilder();
        topDocs.forEach(doc -> context.append(doc.getText()).append("\n"));

        return sendToOpenAI(context.toString(),userQuery);
    }

    private String sendToOpenAI(String context, String query){
        String prompt = "Use the context below to answer:\n" + context + "\n\nQ:" + query + "\nA:";

        return "Response from GPT" + prompt + ";";

    }

}
