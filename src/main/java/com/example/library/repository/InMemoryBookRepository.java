package com.example.library.repository;

import com.example.library.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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

    @Override
    public List<Book> findByTitleContaining(String title) {
        List<Book> result = new ArrayList<>();
        String needle = title.toLowerCase(Locale.ROOT);
        for (Book book : books) {
            if (book.getTitle().toLowerCase(Locale.ROOT).contains(needle)) {
                result.add(book);
            }
        }
        return result;
    }
}
