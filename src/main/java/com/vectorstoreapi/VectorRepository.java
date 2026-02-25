package com.vectorstoreapi;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VectorRepository extends JpaRepository<VectorDocument,String> {

    @Query(value = """
SELECT id, text, embedding
from documents order by embedding <-> cast(:queryVector AS vector)
Limit :topK 
""", nativeQuery = true)
    List<VectorDocument> searchSimilar(@Param("queryVector") String queryVector, @Param("topK") int topK);
}
