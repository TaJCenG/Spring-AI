package com.springai.llm_fundamentals.controller;

import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springai.llm_fundamentals.service.ChatService;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/v1/chat")
public class HelloController {

	private static final Logger logger = LoggerFactory.getLogger(HelloController.class);

	@GetMapping("/hello")
	public String sayHello() {

		logger.info("Hello API called");

		logger.debug("Executing sayHello method");

		logger.warn("This is a warning message");

		logger.error("This is an example error log");
		return "Hello Taj! Welcome to Spring Boot.";
	}
	
	@Autowired
	private ChatService chatService;
	
	@GetMapping
	public ChatResponse chat(@RequestParam(name="query") String query) {
		return chatService.chat(query);
	}
	
	@GetMapping("/kimi")
	public String chatWithKimi(@RequestParam String query) {
	    return chatService.chatWithKimi(query);
	}
	
	/*
	 * @GetMapping public ChatResponse chat(@RequestParam(name="query") String
	 * query) { return chatService.chat(query); }
	 */
}