package com.ticket.administrator.config;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAiConfig {

    @Value("${spring.ai.open.api-key}")
    private String openAiApiKey;

    @Bean
    public OpenAIClient openAiClient(){
            return OpenAIOkHttpClient.builder().apiKey(openAiApiKey).build();
    }
}
