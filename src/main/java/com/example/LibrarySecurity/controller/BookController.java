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
import java.util.List;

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
    public ResponseEntity<String> addBook(@Valid @RequestBody BookDTO dto){
        log.info("User {} is adding book: \u007Bdto.title()\u007D by \u007Bdto.author()\u007D", currentUser());
        service.saveBook(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Book is Created Successfully.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) throws BookNotFoundException {
        log.info("User {} deleted book with ID {}", currentUser(), id);
        service.deleteBookById(id);
        return ResponseEntity.ok("Book is Deleted Successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) throws BookNotFoundException {
        log.info("User {} accessed GET /library/books/{}", currentUser(), id);
        return ResponseEntity.ok(service.getBookById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@Valid @RequestBody BookDTO dto, @PathVariable Long id) throws BookNotFoundException {
        log.info("User {} updated book with ID {}: \u007Bdto.title()\u007D by \u007Bdto.author()\u007D", currentUser(), id);
        return ResponseEntity.ok(service.updateBooks(dto, id));
    }

    @GetMapping("/available")
    public List<BookDTO> getAvailable() {
        log.info("User {} accessed GET /library/books/available", currentUser());
        return service.getAvailable();
    }
}
