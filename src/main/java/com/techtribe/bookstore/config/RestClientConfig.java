package com.techtribe.bookstore.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

        @Value("${gutenberg.base-url}")
        private String gutenbergBaseUrl;

        @Value("${gutenberg.api-key}")
        private String gutenbergApiKey;

        @Value("${gutenberg.api-host}")
        private String gutenbergApiHost;

        @Bean
        public RestClient gutenbergRestClient() {
                return RestClient.builder()
                        .baseUrl(gutenbergBaseUrl)
                        .defaultHeader("x-rapidapi-key", gutenbergApiKey)
                        .defaultHeader("x-rapidapi-host", gutenbergApiHost)
                        .build();
        }
}