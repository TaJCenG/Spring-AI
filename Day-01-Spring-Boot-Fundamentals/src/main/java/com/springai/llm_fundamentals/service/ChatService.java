
package com.springai.llm_fundamentals.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class ChatService {

    private final RestClient restClient;

    @Value("${ai.openai.api-key}")
    private String apiKey;

    @Value("${ai.openai.chat.model}")
    private String model;

    public ChatService(RestClient restClient) {
        this.restClient = restClient;
    }

    public String chat(String query) {

        HashMap<String, Object> request = new HashMap<>();

        request.put("model", model);

        request.put("messages", List.of(
                Map.of(
                    "role", "user",
                    "content", query
                )
        ));

        request.put("max_tokens", 65536);
        request.put("temperature", 0.6);
        request.put("top_p", 0.95);
        request.put("stream", false);

        return restClient.post()
                .uri("/v1/chat/completions")
                .header(
                    HttpHeaders.AUTHORIZATION,
                    "Bearer " + apiKey
                )
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(String.class);
    }
}
