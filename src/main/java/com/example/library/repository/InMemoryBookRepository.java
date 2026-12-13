package com.example.library.repository;

import com.example.library.model.Book;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InMemoryBookRepository implements BookRepository {

    private final List<Book> books = List.of(
            new Book(1L, "Clean Code", "Robert C. Martin"),
            new Book(2L, "Effective Java", "Joshua Bloch"),
            new Book(3L, "Clean Architecture", "Robert C. Martin")
    );

    @Override
    public List<Book> findAll() {
        return books;
    }
}
