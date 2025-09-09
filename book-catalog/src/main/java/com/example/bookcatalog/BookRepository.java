
package com.example.bookcatalog;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class BookRepository {
    private final Map<String, Book> store = new ConcurrentHashMap<>();

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(store.get(isbn));
    }

    public List<Book> findAll() {
        return new ArrayList<>(store.values());
    }

    public Book save(Book book) {
        store.put(book.getIsbn(), book);
        return book;
    }
}
