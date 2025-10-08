package com.example.LibrarySecurity.controller;

import com.example.LibrarySecurity.DTOs.BookDTO;
import com.example.LibrarySecurity.exception.BookNotFoundException;
import com.example.LibrarySecurity.service.BookService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/library/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service){
        this.service = service;
    }

    private String currentUser() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @GetMapping
    public ResponseEntity<List<BookDTO>> getAll(){
        log.info("User {} accessed GET /library/books", currentUser());
        return ResponseEntity.ok(service.getAllBooks());
    }

    @PostMapping
    public ResponseEntity<BookDTO> addBook(@Valid @RequestBody BookDTO dto){
        log.info("User {} is adding book: {} by {}", currentUser(), dto.title(), dto.author());
        BookDTO createdBook = service.addBook(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteBook(@PathVariable Long id) throws BookNotFoundException {
        log.info("User {} deleted book with ID {}", currentUser(), id);
        service.deleteBookById(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Book is Deleted Successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) throws BookNotFoundException {
        log.info("User {} accessed GET /library/books/{}", currentUser(), id);
        return ResponseEntity.ok(service.getBookById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@Valid @RequestBody BookDTO dto, @PathVariable Long id) throws BookNotFoundException {
        log.info("User {} updated book with ID {}: {} by {}", currentUser(), id, dto.title(), dto.author());
        BookDTO updatedBook = service.updateBook(dto, id);
        return ResponseEntity.ok(updatedBook);
    }

    @GetMapping("/available")
    public ResponseEntity<List<BookDTO>> getAvailable() {
        log.info("User {} accessed GET /library/books/available", currentUser());
        List<BookDTO> availableBooks = service.getAvailableBooks();
        return ResponseEntity.ok(availableBooks);
    }
}
