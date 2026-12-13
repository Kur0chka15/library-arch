package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.repository.InMemoryBookRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BookServiceTest {

    private final BookService bookService = new BookService(new InMemoryBookRepository());

    @Test
    void findAllBooksReturnsAllBooks() {
        List<Book> books = bookService.findAllBooks();

        assertThat(books).hasSize(3);
        assertThat(books.get(0).getTitle()).isEqualTo("Clean Code");
    }

    @Test
    void searchByTitleReturnsMatchingBooks() {
        List<Book> books = bookService.searchByTitle("clean");

        assertThat(books).hasSize(2);
    }

    @Test
    void searchByTitleIgnoresCaseAndSpaces() {
        List<Book> books = bookService.searchByTitle("  JAVA  ");

        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Effective Java");
    }

    @Test
    void searchByTitleWithEmptyValueReturnsAllBooks() {
        List<Book> books = bookService.searchByTitle("");

        assertThat(books).hasSize(3);
    }
}
