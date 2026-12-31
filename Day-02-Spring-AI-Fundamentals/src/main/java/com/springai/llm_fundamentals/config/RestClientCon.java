package com.springai.llm_fundamentals.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientCon{

	@Bean
	public RestClient restClient() {
		return RestClient.builder().
				baseUrl("https://integrate.api.nvidia.com")
				.build();
		
	}
}