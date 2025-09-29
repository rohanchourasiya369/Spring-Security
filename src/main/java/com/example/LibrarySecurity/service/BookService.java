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

    public void saveBook(BookDTO dto){
        Book book = new Book(dto.title(), dto.author(), dto.available() != null ? dto.available() : true);
        repository.save(book);
    }

    public List<BookDTO> getAllBooks(){
        return repository.findAll()
                .stream()
                .map(b -> new BookDTO(b.getId(), b.getTitle(), b.getAuthor(), b.getAvailable()))
                .toList();
    }

    public BookDTO getBookById(Long id) throws BookNotFoundException {
        Book book = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        return new BookDTO(book.getId(), book.getTitle(), book.getAuthor(), book.getAvailable());
    }

    public void deleteBookById(Long id) throws BookNotFoundException {
        Book book = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
        repository.delete(book);
    }

    public BookDTO updateBooks(BookDTO dto , Long id) throws BookNotFoundException {
        Book existing = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        existing.setTitle(dto.title());
        existing.setAuthor(dto.author());
        if(dto.available() != null){
            existing.setAvailable(dto.available());
        }

        Book book = repository.save(existing);
        return new BookDTO(book.getId(), book.getTitle(), book.getAuthor(), book.getAvailable());
    }

    public List<BookDTO> getAvailable() {
        return repository.findByAvailableTrue()
                .stream()
                .map(b -> new BookDTO(b.getId(), b.getTitle(), b.getAuthor(), b.getAvailable()))
                .toList();
    }


}
