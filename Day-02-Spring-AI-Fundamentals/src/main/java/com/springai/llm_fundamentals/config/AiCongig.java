package com.springai.llm_fundamentals.config;

import java.time.Duration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiCongig {

    @Bean("kimiChatModel")
    public ChatModel kimiChatModel(
            @Value("${NVIDIA_API_KEY}") String apiKey) {

        OpenAiChatOptions options = OpenAiChatOptions.builder()
                .baseUrl("https://integrate.api.nvidia.com/v1")
                .apiKey(apiKey)
                .model("moonshotai/kimi-k3.1-pro")
                .temperature(0.2)
                .maxTokens(4096)
                .timeout(Duration.ofMinutes(5))
                .maxRetries(0)
                .build();

        return OpenAiChatModel.builder()
                .options(options)
                .build();
    }

    @Bean("kimiChatClient")
    public ChatClient kimiChatClient(
            @Qualifier("kimiChatModel") ChatModel chatModel) {

        return ChatClient.builder(chatModel).build();
    }
}