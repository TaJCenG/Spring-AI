
package com.springai.llm_fundamentals.service;

import org.jspecify.annotations.Nullable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

	private final ChatClient aiChatClient;
	 private final ChatClient kimiChatClient;

	@Value("classpath:/prompts/system-prompt.st")
	private Resource resource;

	   public ChatService(
	            @Qualifier("openAiChatModel") ChatModel openAiChatModel,
	            @Qualifier("kimiChatClient") ChatClient kimiChatClient) {

	        this.aiChatClient = ChatClient.builder(openAiChatModel).build();
	        this.kimiChatClient = kimiChatClient;
	    }
	   
	   public String chatWithKimi(String query) {

	        return kimiChatClient
	                .prompt()
	                .user(query)
	                .call()
	                .content();
	    }

	public ChatResponse chat(String query) {

		try {
            return aiChatClient
                    .prompt()
                    .user(query)
                    .call()
                    .chatResponse();
        } catch (Exception e) {
            throw e;
        }
    }
	
	
	// Prompt systemPrompt = new Prompt(new SystemMessage(resource));
//    SystemPromptTemplate systemPromptTemplate = SystemPromptTemplate.builder()
//            .resource(resource).build();
//Prompt systemPrompt = systemPromptTemplate.create(Map.of("user", "Taj"));

	/*
	 * public ChatResponse chat(String query) {
	 * 
	 * UserMessage userMessage = new UserMessage(query); SystemMessage systemMessage
	 * = new SystemMessage("You are a senior java developer");
	 * 
	 * return aiChatClient .prompt() .system(systemMessage.getText())
	 * .user(userMessage.getText()) .call() .chatResponse(); }
	 */
}
