
package com.example.borrowing;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {
    private final WebClient client;

    public BorrowController(WebClient client) {
        this.client = client;
    }

    @PostMapping
    public Mono<ResponseEntity<BorrowResponse>> borrow(@Valid @RequestBody BorrowRequest req) {
        return client.get()
                .uri("/api/books/{isbn}", req.getIsbn())
                .retrieve()
                .bodyToMono(BookDTO.class)
                .map(book -> {
                    // In phase 1 we just verify the book exists; inventory/reservations can be added later
                    String id = UUID.randomUUID().toString();
                    String msg = "Borrowed '" + book.getTitle() + "' (" + book.getIsbn() + ") for user " + req.getUserId();
                    return ResponseEntity.ok(new BorrowResponse(id, "OK", msg));
                })
                .onErrorResume(ex -> {
                    String msg = "Failed to borrow: " + ex.getMessage();
                    return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new BorrowResponse(null, "ERROR", msg)));
                });
    }
}
