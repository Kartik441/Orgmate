package com.ai_project.orgmate.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.OllamaEmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RagConfig {

    @Bean
    public RestClient ollamaRestClient(@Value("${spring.ai.ollama.base-url}") String baseUrl) {
        return RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    // @Bean
    // public EmbeddingModel embeddingModel(RestClient ollamaRestClient) {
    // // Uses spring.ai.ollama.embedding.* options for model name

    // return new OllamaEmbeddingModel(ollamaRestClient);

    // }

    @Bean
    public VectorStore policyVectorStore(EmbeddingModel embeddingModel) {
        return new SimpleVectorStore(embeddingModel);
    }

    @Bean
    public ChatClient chatClient(OllamaChatModel chatModel) {
        // OllamaChatModel is auto-configured by spring-ai-ollama-spring-boot-starter
        return ChatClient.create(chatModel);
    }
}

// Commented code
// package com.ai_project.orgmate.configuration;

// import org.springframework.ai.chat.client.ChatClient;
// import org.springframework.ai.embedding.EmbeddingModel;
// import org.springframework.ai.openai.OpenAiChatModel;
// import org.springframework.ai.openai.OpenAiEmbeddingModel;
// import org.springframework.ai.openai.api.OpenAiApi;
// import org.springframework.ai.vectorstore.SimpleVectorStore;
// import org.springframework.ai.vectorstore.VectorStore;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;

// import org.springframework.beans.factory.annotation.Value;

// @Configuration
// public class RagConfig {

// @Bean
// public ChatClient chatClient(OpenAiChatModel chatModel) {
// // OpenAiChatModel is auto-configured by spring-ai-openai-spring-boot-starter
// return ChatClient.create(chatModel);
// }

// @Bean
// public OpenAiApi openAiApi(@Value("${spring.ai.openai.api-key}") String
// apiKey) {
// return new OpenAiApi(apiKey);
// }

// @Bean
// public EmbeddingModel embeddingModel(OpenAiApi openAiApi) {
// // simplest constructor; options already come from
// spring.ai.openai.embedding.*
// return new OpenAiEmbeddingModel(openAiApi);
// }

// @Bean
// public VectorStore policyVectorStore(EmbeddingModel embeddingModel) {
// return new SimpleVectorStore(embeddingModel);
// }
// }
