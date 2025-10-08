package com.example.LibrarySecurity;

import com.example.LibrarySecurity.DTOs.BookDTO;
import com.example.LibrarySecurity.entity.Book;
import com.example.LibrarySecurity.repository.BookRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional // ensures DB rolls back after each test
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    private Book savedBook;

    @BeforeEach
    void setup() {
        repository.deleteAll(); // clean DB
        // create a unique book for each test
        savedBook = repository.save(new Book(null, "Unique Book " + System.currentTimeMillis(), "Author Test", true));
    }

    @Test
    void getAllBooks_asAdmin_shouldReturnOk() throws Exception {
        mockMvc.perform(get("/library/books")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("admin","admin123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value(savedBook.getTitle()));
    }

    @Test
    void addBook_asAdmin_shouldReturnCreated() throws Exception {
        BookDTO dto = new BookDTO(null, "New Book " + System.currentTimeMillis(), "New Author", true);

        mockMvc.perform(post("/library/books")
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("admin","admin123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated());
    }

    @Test
    void deleteBook_asAdmin_shouldReturnOk() throws Exception {
        // delete the exact book we just saved
        mockMvc.perform(delete("/library/books/" + savedBook.getId())
                        .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("admin","admin123")))
                .andExpect(status().isOk());
    }

    @Test
    void getAllBooks_unauthenticated_shouldReturnUnauthorized() throws Exception {
        mockMvc.perform(get("/library/books"))
                .andExpect(status().isUnauthorized());
    }
}
