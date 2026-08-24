package org.example.hackathon_de05.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RAGService {
    private final PgVectorStore pgVectorStore;

    public String getDocument(Resource resource) {
        if (resource == null || !resource.exists()) {
            throw new RuntimeException("Resource not found");
        }
        TikaDocumentReader reader = new TikaDocumentReader(resource);
        List<Document> documents = reader.get();

        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(1000)
                .withMaxNumChunks(10)
                .withMinChunkSizeChars(6)
                .withKeepSeparator(true)
                .build();
        List<Document> chunks = splitter.apply(documents);
        pgVectorStore.accept(chunks);
        return "File đã được vector hóa và lưu trữ thành công!";
    }
}
