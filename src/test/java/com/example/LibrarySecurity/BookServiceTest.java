package com.example.LibrarySecurity;

import com.example.LibrarySecurity.DTOs.BookDTO;
import com.example.LibrarySecurity.entity.Book;
import com.example.LibrarySecurity.exception.BookNotFoundException;
import com.example.LibrarySecurity.repository.BookRepository;
import com.example.LibrarySecurity.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class BookServiceTest {

    private BookRepository repository;
    private BookService service;

    @BeforeEach
    void setup() {
        repository = Mockito.mock(BookRepository.class);
        service = new BookService(repository);
    }

    @Test
    void testAddBook() {
        BookDTO dto = new BookDTO(null, "Spring Boot", "Rohan", true);
        Book saved = new Book(1L, "Spring Boot", "Rohan", true);

        when(repository.save(any(Book.class))).thenReturn(saved);

        BookDTO result = service.addBook(dto);

        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.title()).isEqualTo("Spring Boot");
    }

    @Test
    void testGetBookById_found() throws BookNotFoundException {
        Book book = new Book(1L, "Java 21", "Author", true);
        when(repository.findById(1L)).thenReturn(Optional.of(book));

        BookDTO dto = service.getBookById(1L);

        assertThat(dto.title()).isEqualTo("Java 21");
    }

    @Test
    void testGetBookById_notFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> service.getBookById(1L));
    }

    @Test
    void testGetAllBooks() {
        when(repository.findAll()).thenReturn(
                List.of(new Book(1L, "Java", "Author", true))
        );

        List<BookDTO> books = service.getAllBooks();

        assertThat(books).hasSize(1);
        assertThat(books.get(0).title()).isEqualTo("Java");
    }
}
