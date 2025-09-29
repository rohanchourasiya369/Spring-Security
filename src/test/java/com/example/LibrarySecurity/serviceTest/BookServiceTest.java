package com.example.LibrarySecurity.serviceTest;

import com.example.LibrarySecurity.DTOs.BookDTO;
import com.example.LibrarySecurity.entity.Book;
import com.example.LibrarySecurity.exception.BookNotFoundException;
import com.example.LibrarySecurity.repository.BookRepository;
import com.example.LibrarySecurity.service.BookService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    private final BookRepository repo = mock(BookRepository.class);
    private final BookService service = new BookService(repo);

    @Test
    void saveBook_callsRepository() {
        BookDTO dto = new BookDTO(null, "Spring Boot", "Rohan", true);
        service.saveBook(dto);
        verify(repo, times(1)).save(any(Book.class));
    }

    @Test
    void getBookById_returnsBook() throws BookNotFoundException {
        Book book = new Book("Title", "Author", true);
        book.setId(1L);
        when(repo.findById(1L)).thenReturn(Optional.of(book));

        BookDTO result = service.getBookById(1L);

        assertEquals("Title", result.title());
        assertEquals("Author", result.author());
    }

    @Test
    void getBookById_throwsNotFound() {
        when(repo.findById(1L)).thenReturn(Optional.empty());
        assertThrows(BookNotFoundException.class, () -> service.getBookById(1L));
    }
}
