package com.example.LibrarySecurity.service;

import com.example.LibrarySecurity.DTOs.BookDTO;
import com.example.LibrarySecurity.entity.Book;
import com.example.LibrarySecurity.exception.BookNotFoundException;
import com.example.LibrarySecurity.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository){
        this.repository = repository;
    }

    public BookDTO addBook(BookDTO dto){
        Book book = new Book(null, dto.title(), dto.author(), dto.available() != null ? dto.available() : true);
        Book saved = repository.save(book);
        return mapToDTO(saved);
    }

    public List<BookDTO> getAllBooks(){
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public BookDTO getBookById(Long id) throws BookNotFoundException {
        Book book = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        return mapToDTO(book);
    }

    public void deleteBookById(Long id) throws BookNotFoundException {
        Book book = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        repository.delete(book);
    }

    public BookDTO updateBook(BookDTO dto , Long id) throws BookNotFoundException {
        Book existing = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        existing.setTitle(dto.title());
        existing.setAuthor(dto.author());
        if(dto.available() != null) existing.setAvailable(dto.available());

        Book updated = repository.save(existing);
        return mapToDTO(updated);
    }

    public List<BookDTO> getAvailableBooks(){
        return repository.findByAvailableTrue()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private BookDTO mapToDTO(Book book){
        return new BookDTO(book.getId(), book.getTitle(), book.getAuthor(), book.getAvailable());
    }
}
