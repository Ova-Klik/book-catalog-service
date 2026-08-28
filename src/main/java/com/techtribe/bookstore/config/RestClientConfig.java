package com.techtribe.bookstore.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${gutendex.base-url}")
    private String gutendexBaseUrl;

    @Bean
    public RestClient gutendexRestClient() {
        return RestClient.builder()
                .baseUrl(gutendexBaseUrl)
                .build();
    }
}