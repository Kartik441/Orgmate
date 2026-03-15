package com.ai_project.orgmate.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Component
public class PolicyIndexer {

    private final VectorStore policyVectorStore;
    private final ResourceLoader resourceLoader;

    public PolicyIndexer(VectorStore policyVectorStore, ResourceLoader resourceLoader) {
        this.policyVectorStore = policyVectorStore;
        this.resourceLoader = resourceLoader;
    }

    @PostConstruct
    public void indexPolicies() throws Exception {
        List<Document> docs = new ArrayList<>();

        docs.addAll(loadAndChunk("classpath:policies/hr_policy.md", "HR_POLICY"));
        docs.addAll(loadAndChunk("classpath:policies/expense_policy.md",
                "EXPENSE_POLICY"));

        // // Store documents (this will embed + index them)
        policyVectorStore.add(docs);
    }

    private List<Document> loadAndChunk(String location, String docType) throws Exception {
        Resource resource = resourceLoader.getResource(location);
        StringBuilder sb = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }

        String fullText = sb.toString();

        // Safety: cap size in case of accidentally huge file
        int maxChars = 200_000; // ~200k chars, adjust as needed
        if (fullText.length() > maxChars) {
            fullText = fullText.substring(0, maxChars);
        }

        return simpleChunk(fullText, docType);
    }

    private List<Document> simpleChunk(String text, String docType) {
        List<Document> chunks = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return chunks;
        }

        // naive chunking: fixed size, no overlap (simpler and safer for now)
        int chunkSize = 800;

        int len = text.length();
        for (int start = 0; start < len; start += chunkSize) {
            int end = Math.min(start + chunkSize, len);
            String chunkContent = text.substring(start, end);

            if (!chunkContent.isBlank()) {
                Document doc = new Document(chunkContent);
                doc.getMetadata().put("source", docType);
                chunks.add(doc);
            }
        }

        return chunks;
    }

    // private List<Document> loadAndChunk(String location, String docType) throws
    // Exception {
    // Resource resource = resourceLoader.getResource(location);
    // StringBuilder sb = new StringBuilder();

    // try (BufferedReader reader = new BufferedReader(
    // new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

    // String line;
    // while ((line = reader.readLine()) != null) {
    // sb.append(line).append("\n");
    // }
    // }

    // String fullText = sb.toString();
    // return simpleChunk(fullText, docType);
    // }

    // private List<Document> simpleChunk(String text, String docType) {
    // List<Document> chunks = new ArrayList<>();
    // try {
    // // naive chunking: split every N characters
    // int chunkSize = 800;
    // int overlap = 100;

    // int start = 0;
    // int len = text.length();

    // while (start < len) {
    // int end = Math.min(start + chunkSize, len);
    // String chunkContent = text.substring(start, end);

    // Document doc = new Document(chunkContent);
    // doc.getMetadata().put("source", docType);
    // chunks.add(doc);

    // start = end - overlap;
    // if (start < 0)
    // start = 0;
    // if (start >= len)
    // break;
    // }

    // } catch (Exception e) {
    // System.out.println("Error chunking text: " + e.getMessage());
    // e.printStackTrace();
    // }

    // return chunks;
    // }
}
