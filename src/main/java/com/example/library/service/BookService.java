package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> searchByTitle(String title) {
        if (title == null) {
            return findAllBooks();
        }
        String trimmed = title.trim();
        if (trimmed.isEmpty()) {
            return findAllBooks();
        }
        return bookRepository.findByTitleContaining(trimmed);
    }
}
