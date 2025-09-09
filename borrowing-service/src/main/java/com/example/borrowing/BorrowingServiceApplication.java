
package com.example.borrowing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class BorrowingServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(BorrowingServiceApplication.class, args);
    }

    @Bean
    public WebClient webClient(BorrowingProperties props) {
        return WebClient.builder()
                .baseUrl(props.getCatalogBaseUrl())
                .build();
    }
}
