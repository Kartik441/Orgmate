package com.ai_project.orgmate.rag;

import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PolicyQaService {

    private final VectorStore policyVectorStore;
    private final ChatClient chatClient;

    public PolicyQaService(VectorStore policyVectorStore, ChatClient chatClient) {
        this.policyVectorStore = policyVectorStore;
        this.chatClient = chatClient;
    }

    public String answerPolicyQuestion(String question) {
        // 1. Retrieve relevant chunks
        List<org.springframework.ai.document.Document> docs = policyVectorStore
                .similaritySearch(SearchRequest.query(question).withTopK(5));

        String context = docs.stream()
                .map(org.springframework.ai.document.Document::getContent)
                .collect(Collectors.joining("\n\n---\n\n"));

        String promptText = """
                You are an assistant that answers questions about company HR and expense policies.
                Answer ONLY based on the context below. If the context is not sufficient, say you don't know.

                Context:
                {context}

                Question:
                {question}
                """;

        PromptTemplate template = new PromptTemplate(promptText);
        Prompt prompt = template.create(Map.of(
                "context", context,
                "question", question));

        ChatClient.CallResponseSpec response = chatClient.prompt(prompt).call(); // chatClient.call(prompt);
        return response.content();
        // return response.getResult().getOutput().getContent();
    }
}
