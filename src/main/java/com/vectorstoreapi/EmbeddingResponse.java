package com.vectorstoreapi;

import java.util.List;

public class EmbeddingResponse {
    private List<EmbeddingData> data;

    public List<EmbeddingData> getData() {
        return data;
    }
    public void setData(List<EmbeddingData> data) {
        this.data = data;
    }


    public static class EmbeddingData {
        private List<Double> embeddings;
        public List<Double> getEmbeddings() {
            return embeddings;
        }
        public void setEmbeddings(List<Double> embeddings) {
            this.embeddings = embeddings;
        }
    }
}
